package com.acme.finance.fpna.headcountplan.preference;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class ScheduledHeadcountPlanManifestPolicies {
    private ScheduledHeadcountPlanManifestPolicies() {}

    /** Counts how many amounts fit in a budget of 30901.0, in order. */
    public static int scheduledHeadcountPlanManifestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 30901.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int scheduledHeadcountPlanManifestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    public static String scheduledHeadcountPlanManifestBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
