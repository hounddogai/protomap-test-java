package com.acme.finance.fpna.planversion.bundle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class PlanVersionBundlePolicies {
    private PlanVersionBundlePolicies() {}

    public static String planVersionBundleBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Counts how many amounts fit in a budget of 90982.0, in order. */
    public static int planVersionBundleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 90982.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int planVersionBundleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }
}
