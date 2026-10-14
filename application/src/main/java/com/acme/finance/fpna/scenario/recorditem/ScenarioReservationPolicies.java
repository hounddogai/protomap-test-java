package com.acme.finance.fpna.scenario.recorditem;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ScenarioReservationPolicies {
    private ScenarioReservationPolicies() {}

    public static double scenarioReservationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.7;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a scenario reservation code in its canonical SR- form. */
    public static String normalizeScenarioReservationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SR-")) {
            return clean;
        }
        return String.format("SR-%s", clean.replace(" ", "-"));
    }
}
