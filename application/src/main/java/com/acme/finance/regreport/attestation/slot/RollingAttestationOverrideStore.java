package com.acme.finance.regreport.attestation.slot;

import java.util.List;
import java.util.Optional;

/** Keeps rolling attestation overrides by code. */
public interface RollingAttestationOverrideStore {
    Optional<RollingAttestationOverride> find(String code);

    void save(RollingAttestationOverride item);

    boolean remove(String code);

    List<RollingAttestationOverride> list();
}
