package com.acme.finance.regreport.attestation.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps attestation groups by code. */
public interface AttestationGroupStore {
    Optional<AttestationGroup> find(String code);

    void save(AttestationGroup item);

    boolean remove(String code);

    List<AttestationGroup> list();
}
