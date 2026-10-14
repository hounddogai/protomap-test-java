package com.acme.finance.fpna.scenario.notice;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ScenarioTierPolicies {
    private ScenarioTierPolicies() {}

    public static double scenarioTierWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.33;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a scenario tier code in its canonical ST- form. */
    public static String normalizeScenarioTierCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ST-")) {
            return clean;
        }
        return String.format("ST-%s", clean.replace(" ", "-"));
    }
}
