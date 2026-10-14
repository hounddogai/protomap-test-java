package com.acme.finance.revrec.standaloneprice.pricemanifest;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class AdaptiveStandalonePriceQuotaPolicies {
    private AdaptiveStandalonePriceQuotaPolicies() {}

    public static String adaptiveStandalonePriceQuotaBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Counts how many amounts fit in a budget of 41557.0, in order. */
    public static int adaptiveStandalonePriceQuotaBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 41557.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double adaptiveStandalonePriceQuotaWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.24;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
