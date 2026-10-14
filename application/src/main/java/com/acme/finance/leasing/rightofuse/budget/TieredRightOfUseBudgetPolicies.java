package com.acme.finance.leasing.rightofuse.budget;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class TieredRightOfUseBudgetPolicies {
    private TieredRightOfUseBudgetPolicies() {}

    /** Counts how many amounts fit in a budget of 34241.0, in order. */
    public static int tieredRightOfUseBudgetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 34241.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a tiered right of use budget code in its canonical TROUB- form. */
    public static String normalizeTieredRightOfUseBudgetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TROUB-")) {
            return clean;
        }
        return String.format("TROUB-%s", clean.replace(" ", "-"));
    }

    public static double tieredRightOfUseBudgetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.43;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
