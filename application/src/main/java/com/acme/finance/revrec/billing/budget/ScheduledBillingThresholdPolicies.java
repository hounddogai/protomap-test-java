package com.acme.finance.revrec.billing.budget;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class ScheduledBillingThresholdPolicies {
    private ScheduledBillingThresholdPolicies() {}

    public static int scheduledBillingThresholdSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }

    /** Counts how many amounts fit in a budget of 87178.0, in order. */
    public static int scheduledBillingThresholdBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 87178.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String scheduledBillingThresholdBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Names the band a scheduled billing threshold score falls in. */
    public static String classifyScheduledBillingThreshold(double score) {
        if (score < 23.6) {
            return "watch";
        }
        if (score < 62.3) {
            return "ok";
        }
        if (score < 67.0) {
            return "high";
        }
        if (score < 87.3) {
            return "critical";
        }
        return "medium";
    }
}
