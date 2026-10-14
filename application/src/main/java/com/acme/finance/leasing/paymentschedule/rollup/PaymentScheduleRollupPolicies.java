package com.acme.finance.leasing.paymentschedule.rollup;

import java.util.List;
import java.util.Locale;

public final class PaymentScheduleRollupPolicies {
    private PaymentScheduleRollupPolicies() {}

    /** Puts a payment schedule rollup code in its canonical PSR- form. */
    public static String normalizePaymentScheduleRollupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PSR-")) {
            return clean;
        }
        return String.format("PSR-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 61160.0, in order. */
    public static int paymentScheduleRollupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 61160.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
