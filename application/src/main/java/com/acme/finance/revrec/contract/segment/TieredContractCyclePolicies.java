package com.acme.finance.revrec.contract.segment;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class TieredContractCyclePolicies {
    private TieredContractCyclePolicies() {}

    /** Counts how many amounts fit in a budget of 54002.0, in order. */
    public static int tieredContractCycleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 54002.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String tieredContractCycleBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTieredContractCycle() {
        Policy policy = Retries.defaultPolicy("tiered-contract-cycle");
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
}
