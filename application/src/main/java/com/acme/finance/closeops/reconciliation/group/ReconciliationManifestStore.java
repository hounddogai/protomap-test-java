package com.acme.finance.closeops.reconciliation.group;

import java.util.List;
import java.util.Optional;

/** Keeps reconciliation manifests by code. */
public interface ReconciliationManifestStore {
    Optional<ReconciliationManifest> find(String code);

    void save(ReconciliationManifest item);

    boolean remove(String code);

    List<ReconciliationManifest> list();
}
