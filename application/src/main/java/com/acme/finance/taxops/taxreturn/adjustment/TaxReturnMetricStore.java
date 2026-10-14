package com.acme.finance.taxops.taxreturn.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps tax return metrics by code. */
public interface TaxReturnMetricStore {
    Optional<TaxReturnMetric> find(String code);

    void save(TaxReturnMetric item);

    boolean remove(String code);

    List<TaxReturnMetric> list();
}
