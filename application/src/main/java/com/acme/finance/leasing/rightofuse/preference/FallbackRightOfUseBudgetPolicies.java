package com.acme.finance.leasing.rightofuse.preference;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class FallbackRightOfUseBudgetPolicies {
    private FallbackRightOfUseBudgetPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackRightOfUseBudget() {
        Policy policy = Retries.defaultPolicy("fallback-right-of-use-budget");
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

    /** Counts how many amounts fit in a budget of 75937.0, in order. */
    public static int fallbackRightOfUseBudgetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 75937.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int fallbackRightOfUseBudgetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    /** Puts a fallback right of use budget code in its canonical FROUB- form. */
    public static String normalizeFallbackRightOfUseBudgetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FROUB-")) {
            return clean;
        }
        return String.format("FROUB-%s", clean.replace(" ", "-"));
    }
}
