package com.acme.finance.revrec.contract.window;

import java.util.List;
import java.util.Optional;

/** Keeps batched contract forecasts by code. */
public interface BatchedContractForecastStore {
    Optional<BatchedContractForecast> find(String code);

    void save(BatchedContractForecast item);

    boolean remove(String code);

    List<BatchedContractForecast> list();
}
