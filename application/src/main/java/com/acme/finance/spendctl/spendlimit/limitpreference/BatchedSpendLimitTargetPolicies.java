package com.acme.finance.spendctl.spendlimit.limitpreference;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class BatchedSpendLimitTargetPolicies {
    private BatchedSpendLimitTargetPolicies() {}

    public static int batchedSpendLimitTargetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    /** Puts a batched spend limit target code in its canonical BSLT- form. */
    public static String normalizeBatchedSpendLimitTargetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BSLT-")) {
            return clean;
        }
        return String.format("BSLT-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 84345.0, in order. */
    public static int batchedSpendLimitTargetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 84345.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBatchedSpendLimitTarget() {
        Policy policy = Retries.defaultPolicy("batched-spend-limit-target");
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
