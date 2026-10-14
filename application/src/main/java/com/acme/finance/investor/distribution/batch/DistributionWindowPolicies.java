package com.acme.finance.investor.distribution.batch;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class DistributionWindowPolicies {
    private DistributionWindowPolicies() {}

    public static int distributionWindowSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }

    /** Names the band a distribution window score falls in. */
    public static String classifyDistributionWindow(double score) {
        if (score < 24.4) {
            return "medium";
        }
        if (score < 50.9) {
            return "watch";
        }
        return "elevated";
    }

    /** Puts a distribution window code in its canonical DW- form. */
    public static String normalizeDistributionWindowCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DW-")) {
            return clean;
        }
        return String.format("DW-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDistributionWindow() {
        Policy policy = Retries.defaultPolicy("distribution-window");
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
}
