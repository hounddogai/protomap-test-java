package com.acme.finance.revrec.contract.quota;

import java.util.List;
import java.util.Optional;

/** Keeps legacy contract forecasts by code. */
public interface LegacyContractForecastStore {
    Optional<LegacyContractForecast> find(String code);

    void save(LegacyContractForecast item);

    boolean remove(String code);

    List<LegacyContractForecast> list();
}
