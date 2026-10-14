package com.acme.finance.taxops.taxlot.bundle;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class FallbackTaxLotBudgetPolicies {
    private FallbackTaxLotBudgetPolicies() {}

    /** Names the band a fallback tax lot budget score falls in. */
    public static String classifyFallbackTaxLotBudget(double score) {
        if (score < 24.6) {
            return "low";
        }
        if (score < 26.2) {
            return "watch";
        }
        if (score < 53.8) {
            return "medium";
        }
        if (score < 80.8) {
            return "critical";
        }
        return "ok";
    }

    public static double fallbackTaxLotBudgetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.43;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a fallback tax lot budget code in its canonical FTLB- form. */
    public static String normalizeFallbackTaxLotBudgetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FTLB-")) {
            return clean;
        }
        return String.format("FTLB-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackTaxLotBudget() {
        Policy policy = Retries.defaultPolicy("fallback-tax-lot-budget");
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
