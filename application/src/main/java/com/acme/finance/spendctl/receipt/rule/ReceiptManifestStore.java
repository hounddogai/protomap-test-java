package com.acme.finance.spendctl.receipt.rule;

import java.util.List;
import java.util.Optional;

/** Keeps receipt manifests by code. */
public interface ReceiptManifestStore {
    Optional<ReceiptManifest> find(String code);

    void save(ReceiptManifest item);

    boolean remove(String code);

    List<ReceiptManifest> list();
}
