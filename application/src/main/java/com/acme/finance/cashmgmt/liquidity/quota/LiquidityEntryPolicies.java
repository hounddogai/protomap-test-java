package com.acme.finance.cashmgmt.liquidity.quota;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class LiquidityEntryPolicies {
    private LiquidityEntryPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLiquidityEntry() {
        Policy policy = Retries.defaultPolicy("liquidity-entry");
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

    /** Puts a liquidity entry code in its canonical LE- form. */
    public static String normalizeLiquidityEntryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LE-")) {
            return clean;
        }
        return String.format("LE-%s", clean.replace(" ", "-"));
    }

    public static int liquidityEntrySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }
}
