package com.acme.finance.cashmgmt.forecast.plan;

import java.util.List;
import java.util.Optional;

/** Keeps forecast allocations by code. */
public interface ForecastAllocationStore {
    Optional<ForecastAllocation> find(String code);

    void save(ForecastAllocation item);

    boolean remove(String code);

    List<ForecastAllocation> list();
}
