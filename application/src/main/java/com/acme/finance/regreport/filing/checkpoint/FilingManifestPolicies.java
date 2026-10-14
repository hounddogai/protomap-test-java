package com.acme.finance.regreport.filing.checkpoint;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class FilingManifestPolicies {
    private FilingManifestPolicies() {}

    public static int filingManifestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    /** Counts how many amounts fit in a budget of 26929.0, in order. */
    public static int filingManifestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 26929.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a filing manifest score falls in. */
    public static String classifyFilingManifest(double score) {
        if (score < 10.4) {
            return "elevated";
        }
        if (score < 49.6) {
            return "medium";
        }
        if (score < 60.8) {
            return "watch";
        }
        if (score < 96.6) {
            return "minimal";
        }
        return "low";
    }

    public static String filingManifestBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
