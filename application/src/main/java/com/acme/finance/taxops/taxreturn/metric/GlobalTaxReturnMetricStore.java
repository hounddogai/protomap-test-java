package com.acme.finance.taxops.taxreturn.metric;

import java.util.List;
import java.util.Optional;

/** Keeps global tax return metrics by code. */
public interface GlobalTaxReturnMetricStore {
    Optional<GlobalTaxReturnMetric> find(String code);

    void save(GlobalTaxReturnMetric item);

    boolean remove(String code);

    List<GlobalTaxReturnMetric> list();
}
