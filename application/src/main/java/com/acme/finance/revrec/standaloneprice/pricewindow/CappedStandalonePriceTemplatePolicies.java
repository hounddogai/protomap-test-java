package com.acme.finance.revrec.standaloneprice.pricewindow;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class CappedStandalonePriceTemplatePolicies {
    private CappedStandalonePriceTemplatePolicies() {}

    /** Counts how many amounts fit in a budget of 77231.0, in order. */
    public static int cappedStandalonePriceTemplateBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 77231.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String cappedStandalonePriceTemplateBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Names the band a capped standalone price template score falls in. */
    public static String classifyCappedStandalonePriceTemplate(double score) {
        if (score < 22.4) {
            return "watch";
        }
        if (score < 70.1) {
            return "minimal";
        }
        return "critical";
    }
}
