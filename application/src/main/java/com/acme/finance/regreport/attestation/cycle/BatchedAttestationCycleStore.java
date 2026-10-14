package com.acme.finance.regreport.attestation.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps batched attestation cycles by code. */
public interface BatchedAttestationCycleStore {
    Optional<BatchedAttestationCycle> find(String code);

    void save(BatchedAttestationCycle item);

    boolean remove(String code);

    List<BatchedAttestationCycle> list();
}
