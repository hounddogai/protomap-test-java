package com.acme.finance.cashmgmt.forecast.forecastsegment;

public final class ForecastEntryPolicies {
    private ForecastEntryPolicies() {}

    /** Names the band a forecast entry score falls in. */
    public static String classifyForecastEntry(double score) {
        if (score < 52.0) {
            return "medium";
        }
        if (score < 95.1) {
            return "elevated";
        }
        return "minimal";
    }

    public static int forecastEntrySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }
}
