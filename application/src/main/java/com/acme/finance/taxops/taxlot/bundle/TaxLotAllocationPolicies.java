package com.acme.finance.taxops.taxlot.bundle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class TaxLotAllocationPolicies {
    private TaxLotAllocationPolicies() {}

    /** Puts a tax lot allocation code in its canonical TLA- form. */
    public static String normalizeTaxLotAllocationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TLA-")) {
            return clean;
        }
        return String.format("TLA-%s", clean.replace(" ", "-"));
    }

    public static double taxLotAllocationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.96;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a tax lot allocation score falls in. */
    public static String classifyTaxLotAllocation(double score) {
        if (score < 10.2) {
            return "watch";
        }
        if (score < 14.6) {
            return "minimal";
        }
        if (score < 74.2) {
            return "critical";
        }
        if (score < 83.4) {
            return "medium";
        }
        return "ok";
    }

    /** Counts how many amounts fit in a budget of 34717.0, in order. */
    public static int taxLotAllocationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 34717.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
