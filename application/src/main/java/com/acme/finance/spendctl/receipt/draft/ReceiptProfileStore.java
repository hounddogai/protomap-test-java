package com.acme.finance.spendctl.receipt.draft;

import java.util.List;
import java.util.Optional;

/** Keeps receipt profiles by code. */
public interface ReceiptProfileStore {
    Optional<ReceiptProfile> find(String code);

    void save(ReceiptProfile item);

    boolean remove(String code);

    List<ReceiptProfile> list();
}
