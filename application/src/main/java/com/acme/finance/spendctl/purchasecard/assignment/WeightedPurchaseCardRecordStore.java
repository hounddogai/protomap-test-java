package com.acme.finance.spendctl.purchasecard.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps weighted purchase card records by code. */
public interface WeightedPurchaseCardRecordStore {
    Optional<WeightedPurchaseCardRecord> find(String code);

    void save(WeightedPurchaseCardRecord item);

    boolean remove(String code);

    List<WeightedPurchaseCardRecord> list();
}
