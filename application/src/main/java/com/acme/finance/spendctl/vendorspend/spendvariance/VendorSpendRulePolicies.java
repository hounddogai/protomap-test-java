package com.acme.finance.spendctl.vendorspend.spendvariance;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class VendorSpendRulePolicies {
    private VendorSpendRulePolicies() {}

    /** Counts how many amounts fit in a budget of 62798.0, in order. */
    public static int vendorSpendRuleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 62798.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String vendorSpendRuleBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeVendorSpendRule() {
        Policy policy = Retries.defaultPolicy("vendor-spend-rule");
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
}
