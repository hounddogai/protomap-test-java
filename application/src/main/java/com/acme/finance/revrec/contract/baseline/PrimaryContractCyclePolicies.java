package com.acme.finance.revrec.contract.baseline;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class PrimaryContractCyclePolicies {
    private PrimaryContractCyclePolicies() {}

    public static String primaryContractCycleBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Puts a primary contract cycle code in its canonical PCC- form. */
    public static String normalizePrimaryContractCycleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PCC-")) {
            return clean;
        }
        return String.format("PCC-%s", clean.replace(" ", "-"));
    }

    public static double primaryContractCycleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.95;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
