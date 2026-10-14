package com.acme.finance.closeops.consolidation.consolidationtarget;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class ConsolidationBudgetPolicies {
    private ConsolidationBudgetPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeConsolidationBudget() {
        Policy policy = Retries.defaultPolicy("consolidation-budget");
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

    /** Puts a consolidation budget code in its canonical CB- form. */
    public static String normalizeConsolidationBudgetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CB-")) {
            return clean;
        }
        return String.format("CB-%s", clean.replace(" ", "-"));
    }

    public static double consolidationBudgetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.45;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
