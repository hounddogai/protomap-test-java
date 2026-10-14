package com.acme.finance.spendctl.vendorspend.schedule;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class VendorSpendSchedulePolicies {
    private VendorSpendSchedulePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeVendorSpendSchedule() {
        Policy policy = Retries.defaultPolicy("vendor-spend-schedule");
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

    public static int vendorSpendScheduleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 51017.0, in order. */
    public static int vendorSpendScheduleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 51017.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double vendorSpendScheduleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.64;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
