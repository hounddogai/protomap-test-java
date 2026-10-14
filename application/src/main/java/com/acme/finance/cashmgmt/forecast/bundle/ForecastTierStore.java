package com.acme.finance.cashmgmt.forecast.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps forecast tiers by code. */
public interface ForecastTierStore {
    Optional<ForecastTier> find(String code);

    void save(ForecastTier item);

    boolean remove(String code);

    List<ForecastTier> list();
}
