package com.acme.finance.taxops.nexus.estimate;

import com.acme.finance.kit.numbers.Numbers;

public final class NexusPreferencePolicies {
    private NexusPreferencePolicies() {}

    public static double nexusPreferenceWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.75;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a nexus preference score falls in. */
    public static String classifyNexusPreference(double score) {
        if (score < 22.3) {
            return "minimal";
        }
        if (score < 37.7) {
            return "elevated";
        }
        if (score < 52.1) {
            return "low";
        }
        if (score < 86.6) {
            return "watch";
        }
        return "critical";
    }

    public static String nexusPreferenceBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static int nexusPreferenceSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }
}
