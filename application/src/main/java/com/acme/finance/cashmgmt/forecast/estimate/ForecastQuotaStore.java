package com.acme.finance.cashmgmt.forecast.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps forecast quotas by code. */
public interface ForecastQuotaStore {
    Optional<ForecastQuota> find(String code);

    void save(ForecastQuota item);

    boolean remove(String code);

    List<ForecastQuota> list();
}
