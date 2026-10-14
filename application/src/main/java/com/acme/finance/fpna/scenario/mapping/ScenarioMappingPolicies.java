package com.acme.finance.fpna.scenario.mapping;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ScenarioMappingPolicies {
    private ScenarioMappingPolicies() {}

    public static double scenarioMappingWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.63;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a scenario mapping code in its canonical SM- form. */
    public static String normalizeScenarioMappingCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SM-")) {
            return clean;
        }
        return String.format("SM-%s", clean.replace(" ", "-"));
    }
}
