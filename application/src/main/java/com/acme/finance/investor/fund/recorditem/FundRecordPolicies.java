package com.acme.finance.investor.fund.recorditem;

import com.acme.finance.kit.numbers.Numbers;

public final class FundRecordPolicies {
    private FundRecordPolicies() {}

    public static double fundRecordWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.8;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a fund record score falls in. */
    public static String classifyFundRecord(double score) {
        if (score < 22.6) {
            return "elevated";
        }
        if (score < 29.1) {
            return "minimal";
        }
        if (score < 52.3) {
            return "ok";
        }
        if (score < 96.1) {
            return "watch";
        }
        return "high";
    }
}
