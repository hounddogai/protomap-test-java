package com.acme.finance.leasing.lease.notice;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class LeaseMilestonePolicies {
    private LeaseMilestonePolicies() {}

    public static String leaseMilestoneBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLeaseMilestone() {
        Policy policy = Retries.defaultPolicy("lease-milestone");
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

    /** Counts how many amounts fit in a budget of 35848.0, in order. */
    public static int leaseMilestoneBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 35848.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a lease milestone score falls in. */
    public static String classifyLeaseMilestone(double score) {
        if (score < 55.7) {
            return "medium";
        }
        if (score < 98.9) {
            return "watch";
        }
        return "critical";
    }
}
