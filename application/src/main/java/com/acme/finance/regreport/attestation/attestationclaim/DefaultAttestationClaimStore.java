package com.acme.finance.regreport.attestation.attestationclaim;

import java.util.List;
import java.util.Optional;

/** Keeps default attestation claims by code. */
public interface DefaultAttestationClaimStore {
    Optional<DefaultAttestationClaim> find(String code);

    void save(DefaultAttestationClaim item);

    boolean remove(String code);

    List<DefaultAttestationClaim> list();
}
