package com.acme.finance.cashmgmt.liquidity.quota;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class LiquidityQuotaPolicies {
    private LiquidityQuotaPolicies() {}

    public static int liquidityQuotaSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    /** Puts a liquidity quota code in its canonical LQ- form. */
    public static String normalizeLiquidityQuotaCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LQ-")) {
            return clean;
        }
        return String.format("LQ-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLiquidityQuota() {
        Policy policy = Retries.defaultPolicy("liquidity-quota");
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
}
