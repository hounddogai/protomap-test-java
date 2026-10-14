package com.acme.finance.spendctl.policybreach.metric;

import java.util.List;
import java.util.Optional;

/** Keeps rolling policy breach metrics by code. */
public interface RollingPolicyBreachMetricStore {
    Optional<RollingPolicyBreachMetric> find(String code);

    void save(RollingPolicyBreachMetric item);

    boolean remove(String code);

    List<RollingPolicyBreachMetric> list();
}
