package com.acme.finance.investor.commitment.cycle;

import com.acme.finance.kit.numbers.Numbers;

public final class SeasonalCommitmentCyclePolicies {
    private SeasonalCommitmentCyclePolicies() {}

    public static double seasonalCommitmentCycleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.84;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a seasonal commitment cycle score falls in. */
    public static String classifySeasonalCommitmentCycle(double score) {
        if (score < 16.7) {
            return "critical";
        }
        if (score < 28.3) {
            return "ok";
        }
        if (score < 65.2) {
            return "minimal";
        }
        if (score < 72.0) {
            return "elevated";
        }
        return "medium";
    }
}
