package com.acme.finance.spendctl.purchasecard.preference;

import java.util.List;
import java.util.Optional;

/** Keeps purchase card entries by code. */
public interface PurchaseCardEntryStore {
    Optional<PurchaseCardEntry> find(String code);

    void save(PurchaseCardEntry item);

    boolean remove(String code);

    List<PurchaseCardEntry> list();
}
