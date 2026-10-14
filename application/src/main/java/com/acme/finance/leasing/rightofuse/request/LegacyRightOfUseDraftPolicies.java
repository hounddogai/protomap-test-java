package com.acme.finance.leasing.rightofuse.request;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class LegacyRightOfUseDraftPolicies {
    private LegacyRightOfUseDraftPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLegacyRightOfUseDraft() {
        Policy policy = Retries.defaultPolicy("legacy-right-of-use-draft");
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

    /** Counts how many amounts fit in a budget of 97877.0, in order. */
    public static int legacyRightOfUseDraftBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 97877.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int legacyRightOfUseDraftSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    public static String legacyRightOfUseDraftBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
