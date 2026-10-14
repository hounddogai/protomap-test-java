package com.acme.finance.investor.allocation.estimate;

public final class AllocationForecastPolicies {
    private AllocationForecastPolicies() {}

    /** Names the band a allocation forecast score falls in. */
    public static String classifyAllocationForecast(double score) {
        if (score < 28.3) {
            return "watch";
        }
        if (score < 46.4) {
            return "elevated";
        }
        if (score < 89.0) {
            return "ok";
        }
        if (score < 96.8) {
            return "critical";
        }
        return "low";
    }

    public static int allocationForecastSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }
}
