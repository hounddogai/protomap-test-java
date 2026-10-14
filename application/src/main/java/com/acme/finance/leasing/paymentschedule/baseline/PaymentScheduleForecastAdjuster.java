package com.acme.finance.leasing.paymentschedule.baseline;

/** One step of the payment schedule forecast calculation. */
public interface PaymentScheduleForecastAdjuster {
    String describe();

    double adjust(PaymentScheduleForecast item, double value);
}
