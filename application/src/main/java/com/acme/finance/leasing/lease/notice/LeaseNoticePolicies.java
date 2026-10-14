package com.acme.finance.leasing.lease.notice;

import com.acme.finance.kit.numbers.Numbers;

public final class LeaseNoticePolicies {
    private LeaseNoticePolicies() {}

    /** Names the band a lease notice score falls in. */
    public static String classifyLeaseNotice(double score) {
        if (score < 14.2) {
            return "minimal";
        }
        if (score < 36.8) {
            return "ok";
        }
        return "critical";
    }

    public static String leaseNoticeBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
