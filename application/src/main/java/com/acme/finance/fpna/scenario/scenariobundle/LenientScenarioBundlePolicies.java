package com.acme.finance.fpna.scenario.scenariobundle;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class LenientScenarioBundlePolicies {
    private LenientScenarioBundlePolicies() {}

    public static double lenientScenarioBundleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.55;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLenientScenarioBundle() {
        Policy policy = Retries.defaultPolicy("lenient-scenario-bundle");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static int lenientScenarioBundleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    /** Puts a lenient scenario bundle code in its canonical LSB- form. */
    public static String normalizeLenientScenarioBundleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LSB-")) {
            return clean;
        }
        return String.format("LSB-%s", clean.replace(" ", "-"));
    }
}
