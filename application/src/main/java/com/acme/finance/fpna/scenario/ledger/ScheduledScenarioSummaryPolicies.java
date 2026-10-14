package com.acme.finance.fpna.scenario.ledger;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ScheduledScenarioSummaryPolicies {
    private ScheduledScenarioSummaryPolicies() {}

    /** Puts a scheduled scenario summary code in its canonical SSS- form. */
    public static String normalizeScheduledScenarioSummaryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SSS-")) {
            return clean;
        }
        return String.format("SSS-%s", clean.replace(" ", "-"));
    }

    public static double scheduledScenarioSummaryWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.24;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
