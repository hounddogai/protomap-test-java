package com.acme.finance.regreport.statutoryreturn.metric;

import java.util.List;
import java.util.Optional;

/** Keeps statutory return metrics by code. */
public interface StatutoryReturnMetricStore {
    Optional<StatutoryReturnMetric> find(String code);

    void save(StatutoryReturnMetric item);

    boolean remove(String code);

    List<StatutoryReturnMetric> list();
}
