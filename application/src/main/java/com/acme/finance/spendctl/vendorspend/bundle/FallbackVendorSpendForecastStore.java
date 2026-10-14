package com.acme.finance.spendctl.vendorspend.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps fallback vendor spend forecasts by code. */
public interface FallbackVendorSpendForecastStore {
    Optional<FallbackVendorSpendForecast> find(String code);

    void save(FallbackVendorSpendForecast item);

    boolean remove(String code);

    List<FallbackVendorSpendForecast> list();
}
