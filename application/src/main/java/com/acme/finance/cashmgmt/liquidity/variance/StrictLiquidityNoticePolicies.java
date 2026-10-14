package com.acme.finance.cashmgmt.liquidity.variance;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class StrictLiquidityNoticePolicies {
    private StrictLiquidityNoticePolicies() {}

    /** Puts a strict liquidity notice code in its canonical SLN- form. */
    public static String normalizeStrictLiquidityNoticeCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SLN-")) {
            return clean;
        }
        return String.format("SLN-%s", clean.replace(" ", "-"));
    }

    public static String strictLiquidityNoticeBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStrictLiquidityNotice() {
        Policy policy = Retries.defaultPolicy("strict-liquidity-notice");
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
