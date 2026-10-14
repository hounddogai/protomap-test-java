package com.acme.finance.closeops.reconciliation.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps reconciliation forecasts by code. */
public interface ReconciliationForecastStore {
    Optional<ReconciliationForecast> find(String code);

    void save(ReconciliationForecast item);

    boolean remove(String code);

    List<ReconciliationForecast> list();
}
