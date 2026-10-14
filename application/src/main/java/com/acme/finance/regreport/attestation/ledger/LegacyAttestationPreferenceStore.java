package com.acme.finance.regreport.attestation.ledger;

import java.util.List;
import java.util.Optional;

/** Keeps legacy attestation preferences by code. */
public interface LegacyAttestationPreferenceStore {
    Optional<LegacyAttestationPreference> find(String code);

    void save(LegacyAttestationPreference item);

    boolean remove(String code);

    List<LegacyAttestationPreference> list();
}
