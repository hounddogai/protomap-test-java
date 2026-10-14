package com.acme.finance.revrec.standaloneprice.preference;

import com.acme.finance.kit.numbers.Numbers;

public final class ManualStandalonePriceTierPolicies {
    private ManualStandalonePriceTierPolicies() {}

    public static String manualStandalonePriceTierBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a manual standalone price tier score falls in. */
    public static String classifyManualStandalonePriceTier(double score) {
        if (score < 1.8) {
            return "elevated";
        }
        if (score < 6.4) {
            return "watch";
        }
        if (score < 8.8) {
            return "critical";
        }
        if (score < 18.2) {
            return "medium";
        }
        return "high";
    }

    public static double manualStandalonePriceTierWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.59;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
