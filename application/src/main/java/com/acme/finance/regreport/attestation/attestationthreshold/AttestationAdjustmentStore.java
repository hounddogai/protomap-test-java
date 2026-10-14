package com.acme.finance.regreport.attestation.attestationthreshold;

import java.util.List;
import java.util.Optional;

/** Keeps attestation adjustments by code. */
public interface AttestationAdjustmentStore {
    Optional<AttestationAdjustment> find(String code);

    void save(AttestationAdjustment item);

    boolean remove(String code);

    List<AttestationAdjustment> list();
}
