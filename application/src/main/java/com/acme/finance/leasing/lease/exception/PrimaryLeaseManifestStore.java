package com.acme.finance.leasing.lease.exception;

import java.util.List;
import java.util.Optional;

/** Keeps primary lease manifests by code. */
public interface PrimaryLeaseManifestStore {
    Optional<PrimaryLeaseManifest> find(String code);

    void save(PrimaryLeaseManifest item);

    boolean remove(String code);

    List<PrimaryLeaseManifest> list();
}
