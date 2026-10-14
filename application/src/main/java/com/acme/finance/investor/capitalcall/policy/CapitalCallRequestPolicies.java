package com.acme.finance.investor.capitalcall.policy;

import java.util.List;

public final class CapitalCallRequestPolicies {
    private CapitalCallRequestPolicies() {}

    /** Counts how many amounts fit in a budget of 38084.0, in order. */
    public static int capitalCallRequestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 38084.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int capitalCallRequestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }

    /** Names the band a capital call request score falls in. */
    public static String classifyCapitalCallRequest(double score) {
        if (score < 37.1) {
            return "high";
        }
        if (score < 70.8) {
            return "low";
        }
        if (score < 95.2) {
            return "ok";
        }
        return "critical";
    }
}
