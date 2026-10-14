package com.acme.finance.regreport.attestation.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps attestation manifests by code. */
public interface AttestationManifestStore {
    Optional<AttestationManifest> find(String code);

    void save(AttestationManifest item);

    boolean remove(String code);

    List<AttestationManifest> list();
}
