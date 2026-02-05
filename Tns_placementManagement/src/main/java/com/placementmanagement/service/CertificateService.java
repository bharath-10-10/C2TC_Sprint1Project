package com.placementmanagement.service;

import com.placementmanagement.entity.Certificate;

public interface CertificateService {

    Certificate addCertificate(Certificate certificate);

    Certificate updateCertificate(Long id, Certificate certificate);

    Certificate getCertificate(Long id);

    void deleteCertificate(Long id);
}
