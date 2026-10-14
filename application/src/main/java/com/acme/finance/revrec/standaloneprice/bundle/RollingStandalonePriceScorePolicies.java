package com.acme.finance.revrec.standaloneprice.bundle;

import com.acme.finance.kit.numbers.Numbers;

public final class RollingStandalonePriceScorePolicies {
    private RollingStandalonePriceScorePolicies() {}

    public static int rollingStandalonePriceScoreSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }

    public static String rollingStandalonePriceScoreBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
