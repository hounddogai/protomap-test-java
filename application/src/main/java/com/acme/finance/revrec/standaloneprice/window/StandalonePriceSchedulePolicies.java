package com.acme.finance.revrec.standaloneprice.window;

import com.acme.finance.kit.numbers.Numbers;

public final class StandalonePriceSchedulePolicies {
    private StandalonePriceSchedulePolicies() {}

    public static String standalonePriceScheduleBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Names the band a standalone price schedule score falls in. */
    public static String classifyStandalonePriceSchedule(double score) {
        if (score < 17.3) {
            return "elevated";
        }
        if (score < 81.7) {
            return "watch";
        }
        if (score < 89.4) {
            return "medium";
        }
        return "ok";
    }
}
