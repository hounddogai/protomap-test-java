package com.acme.finance.spendctl.vendorspend.variance;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class VendorSpendPreferencePolicies {
    private VendorSpendPreferencePolicies() {}

    /** Counts how many amounts fit in a budget of 96474.0, in order. */
    public static int vendorSpendPreferenceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 96474.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double vendorSpendPreferenceWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.76;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a vendor spend preference score falls in. */
    public static String classifyVendorSpendPreference(double score) {
        if (score < 25.5) {
            return "low";
        }
        if (score < 35.7) {
            return "high";
        }
        if (score < 58.6) {
            return "elevated";
        }
        if (score < 82.0) {
            return "ok";
        }
        return "watch";
    }

    public static String vendorSpendPreferenceBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
