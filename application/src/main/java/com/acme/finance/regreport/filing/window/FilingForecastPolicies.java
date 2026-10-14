package com.acme.finance.regreport.filing.window;

import com.acme.finance.kit.numbers.Numbers;

public final class FilingForecastPolicies {
    private FilingForecastPolicies() {}

    public static int filingForecastSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    public static double filingForecastWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.86;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String filingForecastBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Names the band a filing forecast score falls in. */
    public static String classifyFilingForecast(double score) {
        if (score < 6.1) {
            return "ok";
        }
        if (score < 73.2) {
            return "watch";
        }
        return "medium";
    }
}
