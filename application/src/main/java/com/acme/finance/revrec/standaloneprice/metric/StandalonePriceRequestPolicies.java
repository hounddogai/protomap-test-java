package com.acme.finance.revrec.standaloneprice.metric;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class StandalonePriceRequestPolicies {
    private StandalonePriceRequestPolicies() {}

    /** Names the band a standalone price request score falls in. */
    public static String classifyStandalonePriceRequest(double score) {
        if (score < 59.4) {
            return "elevated";
        }
        if (score < 69.1) {
            return "ok";
        }
        if (score < 79.7) {
            return "minimal";
        }
        return "watch";
    }

    /** Counts how many amounts fit in a budget of 50702.0, in order. */
    public static int standalonePriceRequestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 50702.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int standalonePriceRequestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    public static double standalonePriceRequestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.13;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
