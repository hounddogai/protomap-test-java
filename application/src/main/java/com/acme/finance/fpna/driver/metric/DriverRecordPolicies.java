package com.acme.finance.fpna.driver.metric;

import com.acme.finance.kit.numbers.Numbers;

public final class DriverRecordPolicies {
    private DriverRecordPolicies() {}

    public static String driverRecordBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a driver record score falls in. */
    public static String classifyDriverRecord(double score) {
        if (score < 5.8) {
            return "low";
        }
        if (score < 51.2) {
            return "watch";
        }
        if (score < 81.1) {
            return "medium";
        }
        if (score < 97.2) {
            return "ok";
        }
        return "high";
    }
}
