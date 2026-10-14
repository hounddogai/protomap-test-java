package com.acme.finance.spendctl.purchasecard.plan;

import java.util.List;
import java.util.Optional;

/** Keeps purchase card plans by code. */
public interface PurchaseCardPlanStore {
    Optional<PurchaseCardPlan> find(String code);

    void save(PurchaseCardPlan item);

    boolean remove(String code);

    List<PurchaseCardPlan> list();
}
