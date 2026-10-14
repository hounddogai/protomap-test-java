package com.acme.finance.cashmgmt.liquidity.request;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class LiquidityMetricPolicies {
    private LiquidityMetricPolicies() {}

    public static double liquidityMetricWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.8;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLiquidityMetric() {
        Policy policy = Retries.defaultPolicy("liquidity-metric");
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

    /** Puts a liquidity metric code in its canonical LM- form. */
    public static String normalizeLiquidityMetricCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LM-")) {
            return clean;
        }
        return String.format("LM-%s", clean.replace(" ", "-"));
    }
}
