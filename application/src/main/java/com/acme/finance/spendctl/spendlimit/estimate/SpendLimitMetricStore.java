package com.acme.finance.spendctl.spendlimit.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps spend limit metrics by code. */
public interface SpendLimitMetricStore {
    Optional<SpendLimitMetric> find(String code);

    void save(SpendLimitMetric item);

    boolean remove(String code);

    List<SpendLimitMetric> list();
}
