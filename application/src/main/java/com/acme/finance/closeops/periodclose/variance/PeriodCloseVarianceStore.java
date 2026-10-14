package com.acme.finance.closeops.periodclose.variance;

import java.util.List;
import java.util.Optional;

/** Keeps period close variances by code. */
public interface PeriodCloseVarianceStore {
    Optional<PeriodCloseVariance> find(String code);

    void save(PeriodCloseVariance item);

    boolean remove(String code);

    List<PeriodCloseVariance> list();
}
