package com.acme.finance.revrec.billing.billingsegment;

/** One step of the billing forecast calculation. */
public interface BillingForecastFactor {
    String describe();

    double adjust(BillingForecast item, double value);
}
