package com.acme.finance.taxops.taxlot.group;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class TaxLotForecastPolicies {
    private TaxLotForecastPolicies() {}

    public static String taxLotForecastBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static int taxLotForecastSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 60841.0, in order. */
    public static int taxLotForecastBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 60841.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a tax lot forecast score falls in. */
    public static String classifyTaxLotForecast(double score) {
        if (score < 22.8) {
            return "minimal";
        }
        if (score < 48.4) {
            return "high";
        }
        if (score < 85.4) {
            return "critical";
        }
        return "ok";
    }
}
