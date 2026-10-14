package com.acme.finance.spendctl.purchasecard.budget;

import java.util.List;
import java.util.Optional;

/** Keeps purchase card manifests by code. */
public interface PurchaseCardManifestStore {
    Optional<PurchaseCardManifest> find(String code);

    void save(PurchaseCardManifest item);

    boolean remove(String code);

    List<PurchaseCardManifest> list();
}
