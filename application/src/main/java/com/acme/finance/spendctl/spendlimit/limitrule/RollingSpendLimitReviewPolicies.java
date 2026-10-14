package com.acme.finance.spendctl.spendlimit.limitrule;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class RollingSpendLimitReviewPolicies {
    private RollingSpendLimitReviewPolicies() {}

    /** Puts a rolling spend limit review code in its canonical RSLR- form. */
    public static String normalizeRollingSpendLimitReviewCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RSLR-")) {
            return clean;
        }
        return String.format("RSLR-%s", clean.replace(" ", "-"));
    }

    /** Names the band a rolling spend limit review score falls in. */
    public static String classifyRollingSpendLimitReview(double score) {
        if (score < 25.0) {
            return "elevated";
        }
        if (score < 40.4) {
            return "ok";
        }
        if (score < 49.9) {
            return "low";
        }
        if (score < 80.4) {
            return "high";
        }
        return "watch";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRollingSpendLimitReview() {
        Policy policy = Retries.defaultPolicy("rolling-spend-limit-review");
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

    /** Counts how many amounts fit in a budget of 30663.0, in order. */
    public static int rollingSpendLimitReviewBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 30663.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
