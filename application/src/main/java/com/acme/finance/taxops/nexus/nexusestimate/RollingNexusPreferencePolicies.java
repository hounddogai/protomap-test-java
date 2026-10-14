package com.acme.finance.taxops.nexus.nexusestimate;

public final class RollingNexusPreferencePolicies {
    private RollingNexusPreferencePolicies() {}

    /** Names the band a rolling nexus preference score falls in. */
    public static String classifyRollingNexusPreference(double score) {
        if (score < 22.5) {
            return "high";
        }
        if (score < 80.1) {
            return "critical";
        }
        return "ok";
    }

    public static int rollingNexusPreferenceSpan(int start, int end) {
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
