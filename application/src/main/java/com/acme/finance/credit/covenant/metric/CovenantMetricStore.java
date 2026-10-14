package com.acme.finance.credit.covenant.metric;

import java.util.List;
import java.util.Optional;

/** Keeps covenant metrics by code. */
public interface CovenantMetricStore {
    Optional<CovenantMetric> find(String code);

    void save(CovenantMetric item);

    boolean remove(String code);

    List<CovenantMetric> list();
}
