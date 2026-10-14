package com.acme.finance.spendctl.purchasecard.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps capped purchase card metrics by code. */
public interface CappedPurchaseCardMetricStore {
    Optional<CappedPurchaseCardMetric> find(String code);

    void save(CappedPurchaseCardMetric item);

    boolean remove(String code);

    List<CappedPurchaseCardMetric> list();
}
