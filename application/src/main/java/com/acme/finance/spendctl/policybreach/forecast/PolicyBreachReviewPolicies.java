package com.acme.finance.spendctl.policybreach.forecast;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class PolicyBreachReviewPolicies {
    private PolicyBreachReviewPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePolicyBreachReview() {
        Policy policy = Retries.defaultPolicy("policy-breach-review");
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

    /** Counts how many amounts fit in a budget of 77231.0, in order. */
    public static int policyBreachReviewBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 77231.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String policyBreachReviewBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Puts a policy breach review code in its canonical PBR- form. */
    public static String normalizePolicyBreachReviewCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PBR-")) {
            return clean;
        }
        return String.format("PBR-%s", clean.replace(" ", "-"));
    }
}
