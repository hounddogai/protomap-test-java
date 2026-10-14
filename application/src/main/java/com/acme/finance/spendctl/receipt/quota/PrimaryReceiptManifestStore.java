package com.acme.finance.spendctl.receipt.quota;

import java.util.List;
import java.util.Optional;

/** Keeps primary receipt manifests by code. */
public interface PrimaryReceiptManifestStore {
    Optional<PrimaryReceiptManifest> find(String code);

    void save(PrimaryReceiptManifest item);

    boolean remove(String code);

    List<PrimaryReceiptManifest> list();
}
