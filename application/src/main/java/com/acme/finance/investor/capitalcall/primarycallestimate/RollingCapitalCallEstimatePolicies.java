package com.acme.finance.investor.capitalcall.primarycallestimate;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class RollingCapitalCallEstimatePolicies {
    private RollingCapitalCallEstimatePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRollingCapitalCallEstimate() {
        Policy policy = Retries.defaultPolicy("rolling-capital-call-estimate");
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

    /** Counts how many amounts fit in a budget of 99016.0, in order. */
    public static int rollingCapitalCallEstimateBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 99016.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
