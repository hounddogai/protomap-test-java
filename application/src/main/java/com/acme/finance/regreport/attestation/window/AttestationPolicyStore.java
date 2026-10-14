package com.acme.finance.regreport.attestation.window;

import java.util.List;
import java.util.Optional;

/** Keeps attestation policies by code. */
public interface AttestationPolicyStore {
    Optional<AttestationPolicy> find(String code);

    void save(AttestationPolicy item);

    boolean remove(String code);

    List<AttestationPolicy> list();
}
