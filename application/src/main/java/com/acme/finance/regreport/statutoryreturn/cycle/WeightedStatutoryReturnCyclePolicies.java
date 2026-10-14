package com.acme.finance.regreport.statutoryreturn.cycle;

import com.acme.finance.kit.numbers.Numbers;

public final class WeightedStatutoryReturnCyclePolicies {
    private WeightedStatutoryReturnCyclePolicies() {}

    /** Names the band a weighted statutory return cycle score falls in. */
    public static String classifyWeightedStatutoryReturnCycle(double score) {
        if (score < 4.3) {
            return "medium";
        }
        if (score < 14.3) {
            return "high";
        }
        if (score < 44.4) {
            return "critical";
        }
        return "elevated";
    }

    public static String weightedStatutoryReturnCycleBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
