package com.acme.finance.leasing.renewal.draft;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class RegionalRenewalAssignmentPolicies {
    private RegionalRenewalAssignmentPolicies() {}

    /** Counts how many amounts fit in a budget of 98791.0, in order. */
    public static int regionalRenewalAssignmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 98791.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String regionalRenewalAssignmentBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRegionalRenewalAssignment() {
        Policy policy = Retries.defaultPolicy("regional-renewal-assignment");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static int regionalRenewalAssignmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }
}
