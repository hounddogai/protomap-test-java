package com.acme.finance.revrec.billing.template;

import java.util.List;
import java.util.Optional;

/** Keeps billing metrics by code. */
public interface BillingMetricStore {
    Optional<BillingMetric> find(String code);

    void save(BillingMetric item);

    boolean remove(String code);

    List<BillingMetric> list();
}
