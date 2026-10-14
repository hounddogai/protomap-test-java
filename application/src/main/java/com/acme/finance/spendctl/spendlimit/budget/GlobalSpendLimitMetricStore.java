package com.acme.finance.spendctl.spendlimit.budget;

import java.util.List;
import java.util.Optional;

/** Keeps global spend limit metrics by code. */
public interface GlobalSpendLimitMetricStore {
    Optional<GlobalSpendLimitMetric> find(String code);

    void save(GlobalSpendLimitMetric item);

    boolean remove(String code);

    List<GlobalSpendLimitMetric> list();
}
