package com.acme.finance.regreport.attestation.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps attestation bundles by code. */
public interface AttestationBundleStore {
    Optional<AttestationBundle> find(String code);

    void save(AttestationBundle item);

    boolean remove(String code);

    List<AttestationBundle> list();
}
