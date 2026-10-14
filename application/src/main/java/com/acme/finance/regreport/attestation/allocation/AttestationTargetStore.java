package com.acme.finance.regreport.attestation.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps attestation targets by code. */
public interface AttestationTargetStore {
    Optional<AttestationTarget> find(String code);

    void save(AttestationTarget item);

    boolean remove(String code);

    List<AttestationTarget> list();
}
