package com.acme.finance.revrec.standaloneprice.pricetarget;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class StandalonePriceWindowPolicies {
    private StandalonePriceWindowPolicies() {}

    /** Names the band a standalone price window score falls in. */
    public static String classifyStandalonePriceWindow(double score) {
        if (score < 7.2) {
            return "elevated";
        }
        if (score < 40.3) {
            return "medium";
        }
        if (score < 74.2) {
            return "minimal";
        }
        return "watch";
    }

    public static String standalonePriceWindowBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Counts how many amounts fit in a budget of 85016.0, in order. */
    public static int standalonePriceWindowBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 85016.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
