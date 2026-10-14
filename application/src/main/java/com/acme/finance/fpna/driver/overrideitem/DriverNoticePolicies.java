package com.acme.finance.fpna.driver.overrideitem;

import com.acme.finance.kit.numbers.Numbers;

public final class DriverNoticePolicies {
    private DriverNoticePolicies() {}

    /** Names the band a driver notice score falls in. */
    public static String classifyDriverNotice(double score) {
        if (score < 7.4) {
            return "minimal";
        }
        if (score < 9.9) {
            return "low";
        }
        if (score < 20.3) {
            return "elevated";
        }
        return "ok";
    }

    public static String driverNoticeBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static int driverNoticeSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }
}
