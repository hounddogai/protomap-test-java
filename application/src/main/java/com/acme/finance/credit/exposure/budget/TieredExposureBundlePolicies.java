package com.acme.finance.credit.exposure.budget;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class TieredExposureBundlePolicies {
    private TieredExposureBundlePolicies() {}

    public static double tieredExposureBundleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.48;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a tiered exposure bundle code in its canonical TEB- form. */
    public static String normalizeTieredExposureBundleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TEB-")) {
            return clean;
        }
        return String.format("TEB-%s", clean.replace(" ", "-"));
    }

    public static String tieredExposureBundleBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
