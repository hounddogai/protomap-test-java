package com.acme.finance.regreport.attestation.attestationthreshold;

import java.util.List;
import java.util.Optional;

/** Keeps attestation overrides by code. */
public interface AttestationOverrideStore {
    Optional<AttestationOverride> find(String code);

    void save(AttestationOverride item);

    boolean remove(String code);

    List<AttestationOverride> list();
}
