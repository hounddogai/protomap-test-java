package com.acme.finance.taxops.provision.provisionsummary;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class SeasonalProvisionProfilePolicies {
    private SeasonalProvisionProfilePolicies() {}

    public static double seasonalProvisionProfileWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.15;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 67139.0, in order. */
    public static int seasonalProvisionProfileBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 67139.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a seasonal provision profile score falls in. */
    public static String classifySeasonalProvisionProfile(double score) {
        if (score < 23.0) {
            return "ok";
        }
        if (score < 36.3) {
            return "minimal";
        }
        if (score < 44.8) {
            return "high";
        }
        if (score < 55.1) {
            return "elevated";
        }
        return "low";
    }

    public static int seasonalProvisionProfileSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }
}
