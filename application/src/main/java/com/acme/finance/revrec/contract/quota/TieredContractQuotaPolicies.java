package com.acme.finance.revrec.contract.quota;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class TieredContractQuotaPolicies {
    private TieredContractQuotaPolicies() {}

    public static String tieredContractQuotaBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTieredContractQuota() {
        Policy policy = Retries.defaultPolicy("tiered-contract-quota");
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

    /** Counts how many amounts fit in a budget of 18662.0, in order. */
    public static int tieredContractQuotaBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 18662.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
