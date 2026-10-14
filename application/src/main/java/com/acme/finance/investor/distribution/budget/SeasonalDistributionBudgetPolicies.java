package com.acme.finance.investor.distribution.budget;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class SeasonalDistributionBudgetPolicies {
    private SeasonalDistributionBudgetPolicies() {}

    public static double seasonalDistributionBudgetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.07;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a seasonal distribution budget code in its canonical SDB- form. */
    public static String normalizeSeasonalDistributionBudgetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SDB-")) {
            return clean;
        }
        return String.format("SDB-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSeasonalDistributionBudget() {
        Policy policy = Retries.defaultPolicy("seasonal-distribution-budget");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 1);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
