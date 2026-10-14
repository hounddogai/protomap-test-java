package com.acme.finance.leasing.paymentschedule.baseline;

import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleForecastRules {
    private PaymentScheduleForecastRules() {}

    public static PaymentScheduleForecastValidator defaultPaymentScheduleForecastValidator() {
        return new PaymentScheduleForecastValidator(
                new ArrayList<>(List.of(
                        new PaymentScheduleForecastTimezoneLengthRule(120),
                        new PaymentScheduleForecastAmountRangeRule(10.0, 566.4),
                        new PaymentScheduleForecastAllowedNameRule(new ArrayList<>(List.of("regional"))),
                        new PaymentScheduleForecastCodePrefixRule("REF"))));
    }
}
