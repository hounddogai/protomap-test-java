package com.acme.finance.revrec.deferral.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps deferral forecasts by code. */
public interface DeferralForecastStore {
    Optional<DeferralForecast> find(String code);

    void save(DeferralForecast item);

    boolean remove(String code);

    List<DeferralForecast> list();
}
