package kopo.poly.service.impl;

import kopo.poly.dto.NlpDTO;
import kopo.poly.service.INlpService;
import kr.co.shineware.nlp.komoran.constant.DEFAULT_MODEL;
import kr.co.shineware.nlp.komoran.core.Komoran;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;

@Slf4j
@Service
public class NlpService implements INlpService {

    @Override
    public NlpDTO getNouns(NlpDTO pDTO) throws Exception {
        log.info(this.getClass().getName() + ".getNouns 시작!");

        Komoran komoran = new Komoran(DEFAULT_MODEL.LIGHT);

        String text = pDTO.getText();

        List<String> nouns = komoran.analyze(text).getNouns();

        pDTO.setNouns(nouns);

        log.info(this.getClass().getName() + ".getNouns 종료!");
        return pDTO;
    }
}