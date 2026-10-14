package com.acme.finance.revrec.billing.billingsegment;

import java.util.List;
import java.util.Optional;

/** Keeps billing forecasts by code. */
public interface BillingForecastStore {
    Optional<BillingForecast> find(String code);

    void save(BillingForecast item);

    boolean remove(String code);

    List<BillingForecast> list();
}
