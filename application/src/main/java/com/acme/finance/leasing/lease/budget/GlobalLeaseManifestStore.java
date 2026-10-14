package com.acme.finance.leasing.lease.budget;

import java.util.List;
import java.util.Optional;

/** Keeps global lease manifests by code. */
public interface GlobalLeaseManifestStore {
    Optional<GlobalLeaseManifest> find(String code);

    void save(GlobalLeaseManifest item);

    boolean remove(String code);

    List<GlobalLeaseManifest> list();
}
