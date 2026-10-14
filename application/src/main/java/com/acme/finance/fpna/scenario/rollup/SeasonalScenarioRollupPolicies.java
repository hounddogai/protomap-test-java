package com.acme.finance.fpna.scenario.rollup;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class SeasonalScenarioRollupPolicies {
    private SeasonalScenarioRollupPolicies() {}

    /** Puts a seasonal scenario rollup code in its canonical SSR- form. */
    public static String normalizeSeasonalScenarioRollupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SSR-")) {
            return clean;
        }
        return String.format("SSR-%s", clean.replace(" ", "-"));
    }

    public static String seasonalScenarioRollupBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSeasonalScenarioRollup() {
        Policy policy = Retries.defaultPolicy("seasonal-scenario-rollup");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
