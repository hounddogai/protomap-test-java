package com.acme.finance.regreport.attestation.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps attestation baselines by code. */
public interface AttestationBaselineStore {
    Optional<AttestationBaseline> find(String code);

    void save(AttestationBaseline item);

    boolean remove(String code);

    List<AttestationBaseline> list();
}
