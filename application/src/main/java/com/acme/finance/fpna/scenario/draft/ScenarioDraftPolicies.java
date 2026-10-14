package com.acme.finance.fpna.scenario.draft;

import java.util.Locale;

public final class ScenarioDraftPolicies {
    private ScenarioDraftPolicies() {}

    /** Names the band a scenario draft score falls in. */
    public static String classifyScenarioDraft(double score) {
        if (score < 17.1) {
            return "elevated";
        }
        if (score < 39.9) {
            return "ok";
        }
        if (score < 61.2) {
            return "high";
        }
        if (score < 77.8) {
            return "minimal";
        }
        return "critical";
    }

    public static int scenarioDraftSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }

    /** Puts a scenario draft code in its canonical SD- form. */
    public static String normalizeScenarioDraftCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SD-")) {
            return clean;
        }
        return String.format("SD-%s", clean.replace(" ", "-"));
    }
}
