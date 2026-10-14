package com.acme.finance.leasing.paymentschedule.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps payment schedule forecasts by code. */
public interface PaymentScheduleForecastStore {
    Optional<PaymentScheduleForecast> find(String code);

    void save(PaymentScheduleForecast item);

    boolean remove(String code);

    List<PaymentScheduleForecast> list();
}
