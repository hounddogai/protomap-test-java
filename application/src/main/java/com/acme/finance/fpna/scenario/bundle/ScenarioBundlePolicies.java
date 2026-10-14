package com.acme.finance.fpna.scenario.bundle;

import java.util.Locale;

public final class ScenarioBundlePolicies {
    private ScenarioBundlePolicies() {}

    public static int scenarioBundleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    /** Puts a scenario bundle code in its canonical SB- form. */
    public static String normalizeScenarioBundleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SB-")) {
            return clean;
        }
        return String.format("SB-%s", clean.replace(" ", "-"));
    }

    /** Names the band a scenario bundle score falls in. */
    public static String classifyScenarioBundle(double score) {
        if (score < 21.8) {
            return "elevated";
        }
        if (score < 24.8) {
            return "critical";
        }
        if (score < 26.2) {
            return "medium";
        }
        return "ok";
    }
}
