package com.acme.finance.leasing.paymentschedule.baseline;

import com.acme.finance.kit.numbers.Numbers;

public final class PaymentScheduleForecastPolicies {
    private PaymentScheduleForecastPolicies() {}

    public static String paymentScheduleForecastBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static double paymentScheduleForecastWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.29;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
