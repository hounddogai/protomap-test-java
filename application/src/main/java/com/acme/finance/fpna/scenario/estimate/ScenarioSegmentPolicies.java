package com.acme.finance.fpna.scenario.estimate;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ScenarioSegmentPolicies {
    private ScenarioSegmentPolicies() {}

    public static String scenarioSegmentBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Puts a scenario segment code in its canonical SS- form. */
    public static String normalizeScenarioSegmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SS-")) {
            return clean;
        }
        return String.format("SS-%s", clean.replace(" ", "-"));
    }
}
