package com.acme.finance.regreport.attestation.attestationclaim;

import java.util.List;
import java.util.Optional;

/** Keeps batched attestation batches by code. */
public interface BatchedAttestationBatchStore {
    Optional<BatchedAttestationBatch> find(String code);

    void save(BatchedAttestationBatch item);

    boolean remove(String code);

    List<BatchedAttestationBatch> list();
}
