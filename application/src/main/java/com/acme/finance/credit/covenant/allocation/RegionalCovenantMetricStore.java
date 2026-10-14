package com.acme.finance.credit.covenant.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps regional covenant metrics by code. */
public interface RegionalCovenantMetricStore {
    Optional<RegionalCovenantMetric> find(String code);

    void save(RegionalCovenantMetric item);

    boolean remove(String code);

    List<RegionalCovenantMetric> list();
}
