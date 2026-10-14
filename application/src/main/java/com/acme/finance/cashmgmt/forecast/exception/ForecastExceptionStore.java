package com.acme.finance.cashmgmt.forecast.exception;

import java.util.List;
import java.util.Optional;

/** Keeps forecast exceptions by code. */
public interface ForecastExceptionStore {
    Optional<ForecastException> find(String code);

    void save(ForecastException item);

    boolean remove(String code);

    List<ForecastException> list();
}
