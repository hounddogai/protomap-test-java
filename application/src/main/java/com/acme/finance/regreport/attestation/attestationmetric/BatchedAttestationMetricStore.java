package com.acme.finance.regreport.attestation.attestationmetric;

import java.util.List;
import java.util.Optional;

/** Keeps batched attestation metrics by code. */
public interface BatchedAttestationMetricStore {
    Optional<BatchedAttestationMetric> find(String code);

    void save(BatchedAttestationMetric item);

    boolean remove(String code);

    List<BatchedAttestationMetric> list();
}
