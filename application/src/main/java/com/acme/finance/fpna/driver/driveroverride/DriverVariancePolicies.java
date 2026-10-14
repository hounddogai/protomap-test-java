package com.acme.finance.fpna.driver.driveroverride;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class DriverVariancePolicies {
    private DriverVariancePolicies() {}

    public static String driverVarianceBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Counts how many amounts fit in a budget of 79289.0, in order. */
    public static int driverVarianceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 79289.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a driver variance score falls in. */
    public static String classifyDriverVariance(double score) {
        if (score < 33.9) {
            return "critical";
        }
        if (score < 62.6) {
            return "medium";
        }
        return "low";
    }

    public static double driverVarianceWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.15;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
