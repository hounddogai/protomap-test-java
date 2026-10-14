package com.acme.finance.spendctl.purchasecard.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps purchase card adjustments by code. */
public interface PurchaseCardAdjustmentStore {
    Optional<PurchaseCardAdjustment> find(String code);

    void save(PurchaseCardAdjustment item);

    boolean remove(String code);

    List<PurchaseCardAdjustment> list();
}
