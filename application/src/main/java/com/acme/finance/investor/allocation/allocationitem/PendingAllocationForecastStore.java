package com.acme.finance.investor.allocation.allocationitem;

import java.util.List;
import java.util.Optional;

/** Keeps pending allocation forecasts by code. */
public interface PendingAllocationForecastStore {
    Optional<PendingAllocationForecast> find(String code);

    void save(PendingAllocationForecast item);

    boolean remove(String code);

    List<PendingAllocationForecast> list();
}
