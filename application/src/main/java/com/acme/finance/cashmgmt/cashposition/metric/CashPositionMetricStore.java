package com.acme.finance.cashmgmt.cashposition.metric;

import java.util.List;
import java.util.Optional;

/** Keeps cash position metrics by code. */
public interface CashPositionMetricStore {
    Optional<CashPositionMetric> find(String code);

    void save(CashPositionMetric item);

    boolean remove(String code);

    List<CashPositionMetric> list();
}
