package kopo.poly;

import kopo.poly.dto.OcrDTO;
import kopo.poly.dto.NlpDTO;
import kopo.poly.service.IOcrService;
import kopo.poly.service.INlpService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.core.io.ClassPathResource;

import java.util.*;

@Slf4j
@RequiredArgsConstructor
@SpringBootApplication
public class SpringAiBasicApplication implements CommandLineRunner {

    private final IOcrService ocrService;
    private final INlpService nlpService;

    public static void main(String[] args) {
        SpringApplication.run(SpringAiBasicApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        log.info("스프링 부트 프로그램 시작!");


        ClassPathResource resource = new ClassPathResource("image/sample01.png");
        String filePath = resource.getFile().getAbsolutePath();

        OcrDTO pDTO = new OcrDTO();
        pDTO.setFilePath(filePath);

        OcrDTO rDTO = ocrService.getOcrForImage(pDTO);
        String ocrResult = rDTO.getResult();

        log.info("▶ 이미지 글자 추출 성공!");


        NlpDTO nNlpDTO = new NlpDTO();
        nNlpDTO.setText(ocrResult);

        NlpDTO rNlpDTO = nlpService.getNouns(nNlpDTO);
        List<String> nouns = rNlpDTO.getNouns();


        Map<String, Integer> wordCountMap = new HashMap<>();

         for (String noun : nouns) {
            if (noun.length() > 1) {
                wordCountMap.put(noun, wordCountMap.getOrDefault(noun, 0) + 1);
            }
        }


        List<Map.Entry<String, Integer>> wordList = new ArrayList<>(wordCountMap.entrySet());
        wordList.sort((o1, o2) -> o2.getValue().compareTo(o1.getValue()));


        log.info("========================================");
        log.info("★ 뉴스 기사 내 단어 빈도수 TOP 10 ★");
        log.info("========================================");
        int rank = 1;
        for (Map.Entry<String, Integer> entry : wordList) {
            log.info(rank + "위 : " + entry.getKey() + " (등장 횟수: " + entry.getValue() + "회)");
            if (rank++ >= 10) break;
        }
        log.info("========================================");
    }
}