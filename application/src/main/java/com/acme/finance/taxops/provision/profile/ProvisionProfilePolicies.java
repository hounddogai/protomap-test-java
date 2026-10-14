package com.acme.finance.taxops.provision.profile;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class ProvisionProfilePolicies {
    private ProvisionProfilePolicies() {}

    public static int provisionProfileSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    /** Names the band a provision profile score falls in. */
    public static String classifyProvisionProfile(double score) {
        if (score < 88.6) {
            return "elevated";
        }
        if (score < 99.3) {
            return "medium";
        }
        return "high";
    }

    /** Counts how many amounts fit in a budget of 2911.0, in order. */
    public static int provisionProfileBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 2911.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String provisionProfileBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
