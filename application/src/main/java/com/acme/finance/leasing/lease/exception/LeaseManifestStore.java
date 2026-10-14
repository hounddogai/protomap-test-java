package com.acme.finance.leasing.lease.exception;

import java.util.List;
import java.util.Optional;

/** Keeps lease manifests by code. */
public interface LeaseManifestStore {
    Optional<LeaseManifest> find(String code);

    void save(LeaseManifest item);

    boolean remove(String code);

    List<LeaseManifest> list();
}
