package com.acme.finance.cashmgmt.forecast.exception;

import java.util.List;
import java.util.Optional;

/** Keeps forecast variances by code. */
public interface ForecastVarianceStore {
    Optional<ForecastVariance> find(String code);

    void save(ForecastVariance item);

    boolean remove(String code);

    List<ForecastVariance> list();
}
