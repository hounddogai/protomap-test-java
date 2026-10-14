package com.acme.finance.revrec.standaloneprice.rule;

import com.acme.finance.kit.numbers.Numbers;

public final class StandalonePriceSlotPolicies {
    private StandalonePriceSlotPolicies() {}

    public static String standalonePriceSlotBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static double standalonePriceSlotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.94;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
