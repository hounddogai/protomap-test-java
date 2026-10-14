package com.acme.finance.revrec.contract.agreement;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class ContractSegmentPolicies {
    private ContractSegmentPolicies() {}

    public static double contractSegmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.01;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 26754.0, in order. */
    public static int contractSegmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 26754.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int contractSegmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a contract segment score falls in. */
    public static String classifyContractSegment(double score) {
        if (score < 24.3) {
            return "medium";
        }
        if (score < 41.2) {
            return "watch";
        }
        if (score < 58.3) {
            return "high";
        }
        return "minimal";
    }
}
