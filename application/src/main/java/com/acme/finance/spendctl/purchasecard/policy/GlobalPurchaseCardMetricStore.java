package com.acme.finance.spendctl.purchasecard.policy;

import java.util.List;
import java.util.Optional;

/** Keeps global purchase card metrics by code. */
public interface GlobalPurchaseCardMetricStore {
    Optional<GlobalPurchaseCardMetric> find(String code);

    void save(GlobalPurchaseCardMetric item);

    boolean remove(String code);

    List<GlobalPurchaseCardMetric> list();
}
