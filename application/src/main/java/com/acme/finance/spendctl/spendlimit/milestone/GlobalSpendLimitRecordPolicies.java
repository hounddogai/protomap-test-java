package com.acme.finance.spendctl.spendlimit.milestone;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class GlobalSpendLimitRecordPolicies {
    private GlobalSpendLimitRecordPolicies() {}

    /** Counts how many amounts fit in a budget of 51949.0, in order. */
    public static int globalSpendLimitRecordBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 51949.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalSpendLimitRecord() {
        Policy policy = Retries.defaultPolicy("global-spend-limit-record");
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

    public static int globalSpendLimitRecordSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }
}
