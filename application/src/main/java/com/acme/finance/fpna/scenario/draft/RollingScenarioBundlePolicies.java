package com.acme.finance.fpna.scenario.draft;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class RollingScenarioBundlePolicies {
    private RollingScenarioBundlePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRollingScenarioBundle() {
        Policy policy = Retries.defaultPolicy("rolling-scenario-bundle");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 4);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Puts a rolling scenario bundle code in its canonical RSB- form. */
    public static String normalizeRollingScenarioBundleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RSB-")) {
            return clean;
        }
        return String.format("RSB-%s", clean.replace(" ", "-"));
    }

    public static String rollingScenarioBundleBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
