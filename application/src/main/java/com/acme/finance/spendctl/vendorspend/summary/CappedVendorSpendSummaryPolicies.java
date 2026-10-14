package com.acme.finance.spendctl.vendorspend.summary;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class CappedVendorSpendSummaryPolicies {
    private CappedVendorSpendSummaryPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCappedVendorSpendSummary() {
        Policy policy = Retries.defaultPolicy("capped-vendor-spend-summary");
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

    /** Counts how many amounts fit in a budget of 44608.0, in order. */
    public static int cappedVendorSpendSummaryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 44608.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String cappedVendorSpendSummaryBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static double cappedVendorSpendSummaryWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.35;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
