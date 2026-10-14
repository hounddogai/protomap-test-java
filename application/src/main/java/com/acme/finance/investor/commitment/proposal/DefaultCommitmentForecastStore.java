package com.acme.finance.investor.commitment.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps default commitment forecasts by code. */
public interface DefaultCommitmentForecastStore {
    Optional<DefaultCommitmentForecast> find(String code);

    void save(DefaultCommitmentForecast item);

    boolean remove(String code);

    List<DefaultCommitmentForecast> list();
}
