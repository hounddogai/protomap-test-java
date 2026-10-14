package com.acme.finance.spendctl.policybreach.breachwindow;

import com.acme.finance.kit.numbers.Numbers;

public final class SeasonalPolicyBreachForecastPolicies {
    private SeasonalPolicyBreachForecastPolicies() {}

    public static int seasonalPolicyBreachForecastSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    public static String seasonalPolicyBreachForecastBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
