package com.acme.finance.revrec.contract.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps contract forecasts by code. */
public interface ContractForecastStore {
    Optional<ContractForecast> find(String code);

    void save(ContractForecast item);

    boolean remove(String code);

    List<ContractForecast> list();
}
