package com.acme.finance.regreport.validation.score;

import com.acme.finance.kit.numbers.Numbers;

public final class ValidationCheckpointPolicies {
    private ValidationCheckpointPolicies() {}

    public static double validationCheckpointWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.19;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a validation checkpoint score falls in. */
    public static String classifyValidationCheckpoint(double score) {
        if (score < 6.3) {
            return "high";
        }
        if (score < 71.1) {
            return "watch";
        }
        if (score < 99.8) {
            return "ok";
        }
        return "elevated";
    }
}
