package com.acme.finance.revrec.deferral.schedule;

import java.util.List;
import java.util.Optional;

/** Keeps manual deferral forecasts by code. */
public interface ManualDeferralForecastStore {
    Optional<ManualDeferralForecast> find(String code);

    void save(ManualDeferralForecast item);

    boolean remove(String code);

    List<ManualDeferralForecast> list();
}
