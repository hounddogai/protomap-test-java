package com.acme.finance.credit.exposure.threshold;

import java.util.List;

public final class ExposureNoticePolicies {
    private ExposureNoticePolicies() {}

    /** Names the band a exposure notice score falls in. */
    public static String classifyExposureNotice(double score) {
        if (score < 47.6) {
            return "critical";
        }
        if (score < 55.1) {
            return "ok";
        }
        if (score < 72.0) {
            return "low";
        }
        if (score < 91.1) {
            return "high";
        }
        return "minimal";
    }

    /** Counts how many amounts fit in a budget of 64700.0, in order. */
    public static int exposureNoticeBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 64700.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
