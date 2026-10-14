package com.acme.finance.regreport.attestation.tier;

import java.util.List;
import java.util.Optional;

/** Keeps attestation requests by code. */
public interface AttestationRequestStore {
    Optional<AttestationRequest> find(String code);

    void save(AttestationRequest item);

    boolean remove(String code);

    List<AttestationRequest> list();
}
