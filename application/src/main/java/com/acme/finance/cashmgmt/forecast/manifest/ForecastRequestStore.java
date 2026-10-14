package com.acme.finance.cashmgmt.forecast.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps forecast requests by code. */
public interface ForecastRequestStore {
    Optional<ForecastRequest> find(String code);

    void save(ForecastRequest item);

    boolean remove(String code);

    List<ForecastRequest> list();
}
