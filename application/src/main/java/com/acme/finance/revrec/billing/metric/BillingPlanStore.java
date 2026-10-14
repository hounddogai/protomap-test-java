package com.acme.finance.revrec.billing.metric;

import java.util.List;
import java.util.Optional;

/** Keeps billing plans by code. */
public interface BillingPlanStore {
    Optional<BillingPlan> find(String code);

    void save(BillingPlan item);

    boolean remove(String code);

    List<BillingPlan> list();
}
