package com.acme.finance.cashmgmt.forecast.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps forecast targets by code. */
public interface ForecastTargetStore {
    Optional<ForecastTarget> find(String code);

    void save(ForecastTarget item);

    boolean remove(String code);

    List<ForecastTarget> list();
}
