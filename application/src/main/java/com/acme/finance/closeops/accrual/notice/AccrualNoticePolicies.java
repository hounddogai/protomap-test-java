package com.acme.finance.closeops.accrual.notice;

import com.acme.finance.kit.numbers.Numbers;

public final class AccrualNoticePolicies {
    private AccrualNoticePolicies() {}

    public static String accrualNoticeBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Names the band a accrual notice score falls in. */
    public static String classifyAccrualNotice(double score) {
        if (score < 13.1) {
            return "minimal";
        }
        if (score < 28.8) {
            return "low";
        }
        if (score < 96.4) {
            return "ok";
        }
        return "medium";
    }
}
