package com.placementmanagement.service;

import com.placementmanagement.entity.Certificate;
import com.placementmanagement.repository.CertificateRepository;
import org.springframework.stereotype.Service;

@Service
public class CertificateServiceImpl implements CertificateService {

    private final CertificateRepository repository;

    public CertificateServiceImpl(CertificateRepository repository) {
        this.repository = repository;
    }

    @Override
    public Certificate addCertificate(Certificate certificate) {
        return repository.save(certificate);
    }

    @Override
    public Certificate updateCertificate(Long id, Certificate certificate) {
        Certificate existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Certificate not found"));

        existing.setYear(certificate.getYear());
        existing.setCollegeName(certificate.getCollegeName());

        return repository.save(existing);
    }

    @Override
    public Certificate getCertificate(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Certificate not found"));
    }

    @Override
    public void deleteCertificate(Long id) {
        repository.deleteById(id);
    }
}
