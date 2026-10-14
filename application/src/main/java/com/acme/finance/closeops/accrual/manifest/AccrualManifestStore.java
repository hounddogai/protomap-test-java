package com.acme.finance.closeops.accrual.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps accrual manifests by code. */
public interface AccrualManifestStore {
    Optional<AccrualManifest> find(String code);

    void save(AccrualManifest item);

    boolean remove(String code);

    List<AccrualManifest> list();
}
