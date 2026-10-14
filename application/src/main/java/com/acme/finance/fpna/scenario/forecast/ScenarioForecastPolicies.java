package com.acme.finance.fpna.scenario.forecast;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ScenarioForecastPolicies {
    private ScenarioForecastPolicies() {}

    public static int scenarioForecastSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    public static String scenarioForecastBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Puts a scenario forecast code in its canonical SF- form. */
    public static String normalizeScenarioForecastCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SF-")) {
            return clean;
        }
        return String.format("SF-%s", clean.replace(" ", "-"));
    }
}
