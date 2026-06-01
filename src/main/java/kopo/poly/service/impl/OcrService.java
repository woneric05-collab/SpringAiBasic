package kopo.poly.service.impl;
import kopo.poly.dto.OcrDTO;
import kopo.poly.service.IOcrService;
import lombok.extern.slf4j.Slf4j;
import net.sourceforge.tess4j.ITesseract;
import net.sourceforge.tess4j.Tesseract;
import org.springframework.stereotype.Service;
import java.io.File;
@Slf4j @Service
public class OcrService implements IOcrService {
    @Override
    public OcrDTO getOcrForImage(OcrDTO pDTO) throws Exception {
        ITesseract instance = new Tesseract();
        instance.setDatapath(IOcrService.MODEL_PATH);
        instance.setLanguage("kor");
        File imageFile = new File(pDTO.getFilePath());
        String result = instance.doOCR(imageFile);
        pDTO.setResult(result);
        return pDTO;
    }
}