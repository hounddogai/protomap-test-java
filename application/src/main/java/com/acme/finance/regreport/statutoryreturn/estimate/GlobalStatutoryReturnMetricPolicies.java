package com.acme.finance.regreport.statutoryreturn.estimate;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class GlobalStatutoryReturnMetricPolicies {
    private GlobalStatutoryReturnMetricPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalStatutoryReturnMetric() {
        Policy policy = Retries.defaultPolicy("global-statutory-return-metric");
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

    /** Puts a global statutory return metric code in its canonical GSRM- form. */
    public static String normalizeGlobalStatutoryReturnMetricCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("GSRM-")) {
            return clean;
        }
        return String.format("GSRM-%s", clean.replace(" ", "-"));
    }

    /** Names the band a global statutory return metric score falls in. */
    public static String classifyGlobalStatutoryReturnMetric(double score) {
        if (score < 17.6) {
            return "critical";
        }
        if (score < 27.5) {
            return "high";
        }
        if (score < 42.6) {
            return "ok";
        }
        if (score < 48.4) {
            return "low";
        }
        return "medium";
    }
}
