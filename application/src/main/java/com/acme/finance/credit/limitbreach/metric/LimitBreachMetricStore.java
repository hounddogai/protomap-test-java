package com.acme.finance.credit.limitbreach.metric;

import java.util.List;
import java.util.Optional;

/** Keeps limit breach metrics by code. */
public interface LimitBreachMetricStore {
    Optional<LimitBreachMetric> find(String code);

    void save(LimitBreachMetric item);

    boolean remove(String code);

    List<LimitBreachMetric> list();
}
