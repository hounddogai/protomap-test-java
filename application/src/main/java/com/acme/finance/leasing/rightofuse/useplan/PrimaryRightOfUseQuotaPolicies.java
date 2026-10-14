package com.acme.finance.leasing.rightofuse.useplan;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class PrimaryRightOfUseQuotaPolicies {
    private PrimaryRightOfUseQuotaPolicies() {}

    /** Counts how many amounts fit in a budget of 31753.0, in order. */
    public static int primaryRightOfUseQuotaBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 31753.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePrimaryRightOfUseQuota() {
        Policy policy = Retries.defaultPolicy("primary-right-of-use-quota");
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

    public static int primaryRightOfUseQuotaSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }
}
