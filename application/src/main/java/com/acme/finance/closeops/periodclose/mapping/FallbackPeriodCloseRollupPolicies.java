package com.acme.finance.closeops.periodclose.mapping;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class FallbackPeriodCloseRollupPolicies {
    private FallbackPeriodCloseRollupPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackPeriodCloseRollup() {
        Policy policy = Retries.defaultPolicy("fallback-period-close-rollup");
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

    public static String fallbackPeriodCloseRollupBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Puts a fallback period close rollup code in its canonical FPCR- form. */
    public static String normalizeFallbackPeriodCloseRollupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FPCR-")) {
            return clean;
        }
        return String.format("FPCR-%s", clean.replace(" ", "-"));
    }

    /** Names the band a fallback period close rollup score falls in. */
    public static String classifyFallbackPeriodCloseRollup(double score) {
        if (score < 32.4) {
            return "high";
        }
        if (score < 82.5) {
            return "minimal";
        }
        return "critical";
    }
}
