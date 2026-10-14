package com.acme.finance.credit.collateral.collateralestimate;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class CollateralAuditPolicies {
    private CollateralAuditPolicies() {}

    /** Counts how many amounts fit in a budget of 36062.0, in order. */
    public static int collateralAuditBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 36062.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int collateralAuditSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }

    /** Puts a collateral audit code in its canonical CA- form. */
    public static String normalizeCollateralAuditCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CA-")) {
            return clean;
        }
        return String.format("CA-%s", clean.replace(" ", "-"));
    }

    public static double collateralAuditWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.5;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
