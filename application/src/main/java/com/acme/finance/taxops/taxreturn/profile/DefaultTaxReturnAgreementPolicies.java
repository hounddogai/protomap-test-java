package com.acme.finance.taxops.taxreturn.profile;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class DefaultTaxReturnAgreementPolicies {
    private DefaultTaxReturnAgreementPolicies() {}

    public static double defaultTaxReturnAgreementWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.95;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String defaultTaxReturnAgreementBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Counts how many amounts fit in a budget of 21069.0, in order. */
    public static int defaultTaxReturnAgreementBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 21069.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a default tax return agreement code in its canonical DTRA- form. */
    public static String normalizeDefaultTaxReturnAgreementCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DTRA-")) {
            return clean;
        }
        return String.format("DTRA-%s", clean.replace(" ", "-"));
    }
}
