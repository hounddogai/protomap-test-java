package com.acme.finance.revrec.billing.metric;

import java.util.List;
import java.util.Optional;

/** Keeps lenient billing metrics by code. */
public interface LenientBillingMetricStore {
    Optional<LenientBillingMetric> find(String code);

    void save(LenientBillingMetric item);

    boolean remove(String code);

    List<LenientBillingMetric> list();
}
