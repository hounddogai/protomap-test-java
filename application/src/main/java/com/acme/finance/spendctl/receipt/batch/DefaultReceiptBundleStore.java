package com.acme.finance.spendctl.receipt.batch;

import java.util.List;
import java.util.Optional;

/** Keeps default receipt bundles by code. */
public interface DefaultReceiptBundleStore {
    Optional<DefaultReceiptBundle> find(String code);

    void save(DefaultReceiptBundle item);

    boolean remove(String code);

    List<DefaultReceiptBundle> list();
}
