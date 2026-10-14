package com.acme.finance.leasing.renewal.schedule;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class WeightedRenewalAgreementPolicies {
    private WeightedRenewalAgreementPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeWeightedRenewalAgreement() {
        Policy policy = Retries.defaultPolicy("weighted-renewal-agreement");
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

    /** Counts how many amounts fit in a budget of 41847.0, in order. */
    public static int weightedRenewalAgreementBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 41847.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int weightedRenewalAgreementSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    public static String weightedRenewalAgreementBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
