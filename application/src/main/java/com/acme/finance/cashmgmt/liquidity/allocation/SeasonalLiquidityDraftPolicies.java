package com.acme.finance.cashmgmt.liquidity.allocation;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class SeasonalLiquidityDraftPolicies {
    private SeasonalLiquidityDraftPolicies() {}

    /** Names the band a seasonal liquidity draft score falls in. */
    public static String classifySeasonalLiquidityDraft(double score) {
        if (score < 70.7) {
            return "critical";
        }
        if (score < 72.1) {
            return "low";
        }
        return "minimal";
    }

    /** Puts a seasonal liquidity draft code in its canonical SLD- form. */
    public static String normalizeSeasonalLiquidityDraftCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SLD-")) {
            return clean;
        }
        return String.format("SLD-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSeasonalLiquidityDraft() {
        Policy policy = Retries.defaultPolicy("seasonal-liquidity-draft");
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
