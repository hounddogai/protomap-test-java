package com.acme.finance.revrec.contract.recorditem;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class ContractAllocationPolicies {
    private ContractAllocationPolicies() {}

    /** Names the band a contract allocation score falls in. */
    public static String classifyContractAllocation(double score) {
        if (score < 17.1) {
            return "ok";
        }
        if (score < 34.4) {
            return "critical";
        }
        return "watch";
    }

    public static String contractAllocationBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static double contractAllocationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.12;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 5498.0, in order. */
    public static int contractAllocationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 5498.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
