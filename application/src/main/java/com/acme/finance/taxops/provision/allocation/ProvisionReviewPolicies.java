package com.acme.finance.taxops.provision.allocation;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class ProvisionReviewPolicies {
    private ProvisionReviewPolicies() {}

    public static int provisionReviewSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 32879.0, in order. */
    public static int provisionReviewBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 32879.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double provisionReviewWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.76;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeProvisionReview() {
        Policy policy = Retries.defaultPolicy("provision-review");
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
}
