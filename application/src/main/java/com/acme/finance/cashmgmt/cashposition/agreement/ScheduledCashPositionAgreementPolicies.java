package com.acme.finance.cashmgmt.cashposition.agreement;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class ScheduledCashPositionAgreementPolicies {
    private ScheduledCashPositionAgreementPolicies() {}

    /** Puts a scheduled cash position agreement code in its canonical SCPA- form. */
    public static String normalizeScheduledCashPositionAgreementCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SCPA-")) {
            return clean;
        }
        return String.format("SCPA-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 51611.0, in order. */
    public static int scheduledCashPositionAgreementBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 51611.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int scheduledCashPositionAgreementSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    public static double scheduledCashPositionAgreementWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.0;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
