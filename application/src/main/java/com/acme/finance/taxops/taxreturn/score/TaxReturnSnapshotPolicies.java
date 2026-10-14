package com.acme.finance.taxops.taxreturn.score;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class TaxReturnSnapshotPolicies {
    private TaxReturnSnapshotPolicies() {}

    /** Puts a tax return snapshot code in its canonical TRS- form. */
    public static String normalizeTaxReturnSnapshotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TRS-")) {
            return clean;
        }
        return String.format("TRS-%s", clean.replace(" ", "-"));
    }

    /** Names the band a tax return snapshot score falls in. */
    public static String classifyTaxReturnSnapshot(double score) {
        if (score < 47.0) {
            return "high";
        }
        if (score < 54.1) {
            return "watch";
        }
        return "elevated";
    }

    /** Counts how many amounts fit in a budget of 37116.0, in order. */
    public static int taxReturnSnapshotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 37116.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double taxReturnSnapshotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.39;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
