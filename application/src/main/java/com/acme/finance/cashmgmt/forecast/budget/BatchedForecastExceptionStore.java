package com.acme.finance.cashmgmt.forecast.budget;

import java.util.List;
import java.util.Optional;

/** Keeps batched forecast exceptions by code. */
public interface BatchedForecastExceptionStore {
    Optional<BatchedForecastException> find(String code);

    void save(BatchedForecastException item);

    boolean remove(String code);

    List<BatchedForecastException> list();
}
