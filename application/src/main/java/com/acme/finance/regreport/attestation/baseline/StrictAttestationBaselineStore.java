package com.acme.finance.regreport.attestation.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps strict attestation baselines by code. */
public interface StrictAttestationBaselineStore {
    Optional<StrictAttestationBaseline> find(String code);

    void save(StrictAttestationBaseline item);

    boolean remove(String code);

    List<StrictAttestationBaseline> list();
}
