package com.acme.finance.closeops.accrual.assignment;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class AccrualRecordPolicies {
    private AccrualRecordPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAccrualRecord() {
        Policy policy = Retries.defaultPolicy("accrual-record");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 2);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Counts how many amounts fit in a budget of 3452.0, in order. */
    public static int accrualRecordBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 3452.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String accrualRecordBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
