package com.acme.finance.leasing.rightofuse.preference;

import java.util.List;
import java.util.Optional;

/** Keeps right of use forecasts by code. */
public interface RightOfUseForecastStore {
    Optional<RightOfUseForecast> find(String code);

    void save(RightOfUseForecast item);

    boolean remove(String code);

    List<RightOfUseForecast> list();
}
