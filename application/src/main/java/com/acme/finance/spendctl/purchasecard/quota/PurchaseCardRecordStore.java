package com.acme.finance.spendctl.purchasecard.quota;

import java.util.List;
import java.util.Optional;

/** Keeps purchase card records by code. */
public interface PurchaseCardRecordStore {
    Optional<PurchaseCardRecord> find(String code);

    void save(PurchaseCardRecord item);

    boolean remove(String code);

    List<PurchaseCardRecord> list();
}
