package com.acme.finance.cashmgmt.pool.notice;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal pool metrics by code. */
public interface SeasonalPoolMetricStore {
    Optional<SeasonalPoolMetric> find(String code);

    void save(SeasonalPoolMetric item);

    boolean remove(String code);

    List<SeasonalPoolMetric> list();
}
