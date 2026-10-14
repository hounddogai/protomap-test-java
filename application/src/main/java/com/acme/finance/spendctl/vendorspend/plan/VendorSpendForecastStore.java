package com.acme.finance.spendctl.vendorspend.plan;

import java.util.List;
import java.util.Optional;

/** Keeps vendor spend forecasts by code. */
public interface VendorSpendForecastStore {
    Optional<VendorSpendForecast> find(String code);

    void save(VendorSpendForecast item);

    boolean remove(String code);

    List<VendorSpendForecast> list();
}
