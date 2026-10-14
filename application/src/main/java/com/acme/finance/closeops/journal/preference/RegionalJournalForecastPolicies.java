package com.acme.finance.closeops.journal.preference;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class RegionalJournalForecastPolicies {
    private RegionalJournalForecastPolicies() {}

    public static int regionalJournalForecastSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a regional journal forecast score falls in. */
    public static String classifyRegionalJournalForecast(double score) {
        if (score < 36.6) {
            return "critical";
        }
        if (score < 40.3) {
            return "low";
        }
        if (score < 45.0) {
            return "ok";
        }
        return "high";
    }

    /** Counts how many amounts fit in a budget of 37788.0, in order. */
    public static int regionalJournalForecastBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 37788.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String regionalJournalForecastBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
