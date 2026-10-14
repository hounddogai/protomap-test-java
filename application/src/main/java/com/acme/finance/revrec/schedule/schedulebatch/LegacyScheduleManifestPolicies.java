package com.acme.finance.revrec.schedule.schedulebatch;

import com.acme.finance.kit.numbers.Numbers;

public final class LegacyScheduleManifestPolicies {
    private LegacyScheduleManifestPolicies() {}

    public static String legacyScheduleManifestBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a legacy schedule manifest score falls in. */
    public static String classifyLegacyScheduleManifest(double score) {
        if (score < 18.9) {
            return "ok";
        }
        if (score < 30.2) {
            return "high";
        }
        return "minimal";
    }
}
