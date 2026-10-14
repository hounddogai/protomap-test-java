package com.acme.finance.closeops.accrual.slot;

import java.util.List;
import java.util.Optional;

/** Keeps pending accrual manifests by code. */
public interface PendingAccrualManifestStore {
    Optional<PendingAccrualManifest> find(String code);

    void save(PendingAccrualManifest item);

    boolean remove(String code);

    List<PendingAccrualManifest> list();
}
