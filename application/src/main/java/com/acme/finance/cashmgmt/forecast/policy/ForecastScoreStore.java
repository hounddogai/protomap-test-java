package com.acme.finance.cashmgmt.forecast.policy;

import java.util.List;
import java.util.Optional;

/** Keeps forecast scores by code. */
public interface ForecastScoreStore {
    Optional<ForecastScore> find(String code);

    void save(ForecastScore item);

    boolean remove(String code);

    List<ForecastScore> list();
}
