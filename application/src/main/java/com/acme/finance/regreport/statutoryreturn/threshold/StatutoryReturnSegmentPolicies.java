package com.acme.finance.regreport.statutoryreturn.threshold;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class StatutoryReturnSegmentPolicies {
    private StatutoryReturnSegmentPolicies() {}

    public static String statutoryReturnSegmentBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStatutoryReturnSegment() {
        Policy policy = Retries.defaultPolicy("statutory-return-segment");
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

    public static int statutoryReturnSegmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    /** Counts how many amounts fit in a budget of 13555.0, in order. */
    public static int statutoryReturnSegmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 13555.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
