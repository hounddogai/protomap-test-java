package com.acme.finance.regreport.attestation.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps attestation digests by code. */
public interface AttestationDigestStore {
    Optional<AttestationDigest> find(String code);

    void save(AttestationDigest item);

    boolean remove(String code);

    List<AttestationDigest> list();
}
