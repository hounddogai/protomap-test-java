package com.acme.finance.regreport.attestation.attestationmetric;

import java.util.List;
import java.util.Optional;

/** Keeps fallback attestation thresholds by code. */
public interface FallbackAttestationThresholdStore {
    Optional<FallbackAttestationThreshold> find(String code);

    void save(FallbackAttestationThreshold item);

    boolean remove(String code);

    List<FallbackAttestationThreshold> list();
}
