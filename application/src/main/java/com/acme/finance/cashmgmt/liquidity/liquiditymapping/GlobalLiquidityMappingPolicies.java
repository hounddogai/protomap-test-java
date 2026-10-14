package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class GlobalLiquidityMappingPolicies {
    private GlobalLiquidityMappingPolicies() {}

    /** Puts a global liquidity mapping code in its canonical GLM- form. */
    public static String normalizeGlobalLiquidityMappingCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("GLM-")) {
            return clean;
        }
        return String.format("GLM-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalLiquidityMapping() {
        Policy policy = Retries.defaultPolicy("global-liquidity-mapping");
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

    public static int globalLiquidityMappingSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    /** Counts how many amounts fit in a budget of 35582.0, in order. */
    public static int globalLiquidityMappingBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 35582.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
