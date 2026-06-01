package kopo.poly.service;

import kopo.poly.dto.NlpDTO;

public interface INlpService {

    NlpDTO getNouns(NlpDTO pDTO) throws Exception;
}