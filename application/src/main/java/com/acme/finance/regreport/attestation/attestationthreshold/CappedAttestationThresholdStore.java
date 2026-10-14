package com.acme.finance.regreport.attestation.attestationthreshold;

import java.util.List;
import java.util.Optional;

/** Keeps capped attestation thresholds by code. */
public interface CappedAttestationThresholdStore {
    Optional<CappedAttestationThreshold> find(String code);

    void save(CappedAttestationThreshold item);

    boolean remove(String code);

    List<CappedAttestationThreshold> list();
}
