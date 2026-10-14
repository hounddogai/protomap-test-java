package com.acme.finance.closeops.periodclose.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps period close metrics by code. */
public interface PeriodCloseMetricStore {
    Optional<PeriodCloseMetric> find(String code);

    void save(PeriodCloseMetric item);

    boolean remove(String code);

    List<PeriodCloseMetric> list();
}
