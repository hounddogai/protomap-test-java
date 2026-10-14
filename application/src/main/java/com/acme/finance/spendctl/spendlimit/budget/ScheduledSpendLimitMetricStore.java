package com.acme.finance.spendctl.spendlimit.budget;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled spend limit metrics by code. */
public interface ScheduledSpendLimitMetricStore {
    Optional<ScheduledSpendLimitMetric> find(String code);

    void save(ScheduledSpendLimitMetric item);

    boolean remove(String code);

    List<ScheduledSpendLimitMetric> list();
}
