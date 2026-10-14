package com.acme.finance.regreport.attestation.claim;

import java.util.List;
import java.util.Optional;

/** Keeps legacy attestation claims by code. */
public interface LegacyAttestationClaimStore {
    Optional<LegacyAttestationClaim> find(String code);

    void save(LegacyAttestationClaim item);

    boolean remove(String code);

    List<LegacyAttestationClaim> list();
}
