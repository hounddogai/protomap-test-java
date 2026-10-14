package com.acme.finance.fpna.scenario.scenariobundle;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class RegionalScenarioBatchPolicies {
    private RegionalScenarioBatchPolicies() {}

    public static String regionalScenarioBatchBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRegionalScenarioBatch() {
        Policy policy = Retries.defaultPolicy("regional-scenario-batch");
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

    /** Puts a regional scenario batch code in its canonical RSB- form. */
    public static String normalizeRegionalScenarioBatchCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RSB-")) {
            return clean;
        }
        return String.format("RSB-%s", clean.replace(" ", "-"));
    }
}
