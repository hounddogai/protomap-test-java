package com.acme.finance.regreport.attestation.attestationmetric;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive attestation digests by code. */
public interface AdaptiveAttestationDigestStore {
    Optional<AdaptiveAttestationDigest> find(String code);

    void save(AdaptiveAttestationDigest item);

    boolean remove(String code);

    List<AdaptiveAttestationDigest> list();
}
