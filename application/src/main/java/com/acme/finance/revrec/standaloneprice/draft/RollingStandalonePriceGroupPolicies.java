package com.acme.finance.revrec.standaloneprice.draft;

import com.acme.finance.kit.numbers.Numbers;

public final class RollingStandalonePriceGroupPolicies {
    private RollingStandalonePriceGroupPolicies() {}

    public static String rollingStandalonePriceGroupBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static double rollingStandalonePriceGroupWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.47;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
