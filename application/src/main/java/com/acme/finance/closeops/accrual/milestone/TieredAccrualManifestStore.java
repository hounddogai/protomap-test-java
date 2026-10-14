package com.acme.finance.closeops.accrual.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps tiered accrual manifests by code. */
public interface TieredAccrualManifestStore {
    Optional<TieredAccrualManifest> find(String code);

    void save(TieredAccrualManifest item);

    boolean remove(String code);

    List<TieredAccrualManifest> list();
}
