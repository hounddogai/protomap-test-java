package com.acme.finance.cashmgmt.forecast.forecastsegment;

import java.util.List;
import java.util.Optional;

/** Keeps default forecast tiers by code. */
public interface DefaultForecastTierStore {
    Optional<DefaultForecastTier> find(String code);

    void save(DefaultForecastTier item);

    boolean remove(String code);

    List<DefaultForecastTier> list();
}
