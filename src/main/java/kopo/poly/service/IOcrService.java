package kopo.poly.service;
import kopo.poly.dto.OcrDTO;
public interface IOcrService {
    String MODEL_PATH = "C:/model/tessdata";
    OcrDTO getOcrForImage(OcrDTO pDTO) throws Exception;
}