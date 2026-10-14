package com.acme.finance.fpna.driver.metric;

import com.acme.finance.kit.numbers.Numbers;

public final class DriverMetricPolicies {
    private DriverMetricPolicies() {}

    public static String driverMetricBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static int driverMetricSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }
}
