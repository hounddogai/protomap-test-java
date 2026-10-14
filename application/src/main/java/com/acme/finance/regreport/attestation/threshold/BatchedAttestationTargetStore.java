package com.acme.finance.regreport.attestation.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps batched attestation targets by code. */
public interface BatchedAttestationTargetStore {
    Optional<BatchedAttestationTarget> find(String code);

    void save(BatchedAttestationTarget item);

    boolean remove(String code);

    List<BatchedAttestationTarget> list();
}
