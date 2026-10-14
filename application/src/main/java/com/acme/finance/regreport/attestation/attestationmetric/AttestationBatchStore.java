package com.acme.finance.regreport.attestation.attestationmetric;

import java.util.List;
import java.util.Optional;

/** Keeps attestation batches by code. */
public interface AttestationBatchStore {
    Optional<AttestationBatch> find(String code);

    void save(AttestationBatch item);

    boolean remove(String code);

    List<AttestationBatch> list();
}
