package com.acme.finance.revrec.deferral.checkpoint;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class DeferralAgreementPolicies {
    private DeferralAgreementPolicies() {}

    /** Counts how many amounts fit in a budget of 29716.0, in order. */
    public static int deferralAgreementBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 29716.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String deferralAgreementBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Puts a deferral agreement code in its canonical DA- form. */
    public static String normalizeDeferralAgreementCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DA-")) {
            return clean;
        }
        return String.format("DA-%s", clean.replace(" ", "-"));
    }

    public static double deferralAgreementWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.94;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
