package com.acme.finance.regreport.attestation.claim;

import java.util.List;
import java.util.Optional;

/** Keeps strict attestation requests by code. */
public interface StrictAttestationRequestStore {
    Optional<StrictAttestationRequest> find(String code);

    void save(StrictAttestationRequest item);

    boolean remove(String code);

    List<StrictAttestationRequest> list();
}
