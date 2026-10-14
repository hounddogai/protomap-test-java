package com.acme.finance.investor.capitalcall.metric;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive capital call metrics by code. */
public interface AdaptiveCapitalCallMetricStore {
    Optional<AdaptiveCapitalCallMetric> find(String code);

    void save(AdaptiveCapitalCallMetric item);

    boolean remove(String code);

    List<AdaptiveCapitalCallMetric> list();
}
