package com.acme.finance.spendctl.receipt.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps receipt bundles by code. */
public interface ReceiptBundleStore {
    Optional<ReceiptBundle> find(String code);

    void save(ReceiptBundle item);

    boolean remove(String code);

    List<ReceiptBundle> list();
}
