package com.acme.finance.fpna.scenario.claim;

import com.acme.finance.kit.numbers.Numbers;

public final class CappedScenarioMilestonePolicies {
    private CappedScenarioMilestonePolicies() {}

    /** Names the band a capped scenario milestone score falls in. */
    public static String classifyCappedScenarioMilestone(double score) {
        if (score < 21.5) {
            return "critical";
        }
        if (score < 31.2) {
            return "watch";
        }
        if (score < 60.4) {
            return "minimal";
        }
        if (score < 97.7) {
            return "elevated";
        }
        return "low";
    }

    public static double cappedScenarioMilestoneWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.37;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
