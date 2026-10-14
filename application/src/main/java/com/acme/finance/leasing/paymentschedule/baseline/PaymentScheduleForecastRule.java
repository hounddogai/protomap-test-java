package com.acme.finance.leasing.paymentschedule.baseline;

import java.util.List;

/** A rule a payment schedule forecast must pass. Check returns its problems, or none. */
public interface PaymentScheduleForecastRule {
    List<String> check(PaymentScheduleForecast item);
}
