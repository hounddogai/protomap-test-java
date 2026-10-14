package com.acme.finance.spendctl.purchasecard.cardmilestone;

import java.util.List;
import java.util.Optional;

/** Keeps regional purchase card adjustments by code. */
public interface RegionalPurchaseCardAdjustmentStore {
    Optional<RegionalPurchaseCardAdjustment> find(String code);

    void save(RegionalPurchaseCardAdjustment item);

    boolean remove(String code);

    List<RegionalPurchaseCardAdjustment> list();
}
