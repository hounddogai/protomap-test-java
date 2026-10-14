package com.acme.finance.cashmgmt.liquidity.target;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class LiquidityScorePolicies {
    private LiquidityScorePolicies() {}

    /** Names the band a liquidity score score falls in. */
    public static String classifyLiquidityScore(double score) {
        if (score < 11.7) {
            return "low";
        }
        if (score < 62.0) {
            return "high";
        }
        if (score < 65.9) {
            return "medium";
        }
        return "elevated";
    }

    /** Puts a liquidity score code in its canonical LS- form. */
    public static String normalizeLiquidityScoreCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LS-")) {
            return clean;
        }
        return String.format("LS-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLiquidityScore() {
        Policy policy = Retries.defaultPolicy("liquidity-score");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 2);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static String liquidityScoreBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
