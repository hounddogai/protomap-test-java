package com.acme.finance.regreport.attestation.schedule;

import java.util.List;
import java.util.Optional;

/** Keeps attestation claims by code. */
public interface AttestationClaimStore {
    Optional<AttestationClaim> find(String code);

    void save(AttestationClaim item);

    boolean remove(String code);

    List<AttestationClaim> list();
}
