package com.acme.finance.fpna.scenario.slot;

import com.acme.finance.kit.numbers.Numbers;

public final class ScenarioCyclePolicies {
    private ScenarioCyclePolicies() {}

    /** Names the band a scenario cycle score falls in. */
    public static String classifyScenarioCycle(double score) {
        if (score < 13.7) {
            return "low";
        }
        if (score < 38.2) {
            return "ok";
        }
        if (score < 80.0) {
            return "critical";
        }
        return "minimal";
    }

    public static String scenarioCycleBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
