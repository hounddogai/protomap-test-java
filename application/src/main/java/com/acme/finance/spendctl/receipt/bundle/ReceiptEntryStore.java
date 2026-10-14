package com.acme.finance.spendctl.receipt.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps receipt entries by code. */
public interface ReceiptEntryStore {
    Optional<ReceiptEntry> find(String code);

    void save(ReceiptEntry item);

    boolean remove(String code);

    List<ReceiptEntry> list();
}
