package com.acme.finance.revrec.deferral.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps tiered deferral forecasts by code. */
public interface TieredDeferralForecastStore {
    Optional<TieredDeferralForecast> find(String code);

    void save(TieredDeferralForecast item);

    boolean remove(String code);

    List<TieredDeferralForecast> list();
}
