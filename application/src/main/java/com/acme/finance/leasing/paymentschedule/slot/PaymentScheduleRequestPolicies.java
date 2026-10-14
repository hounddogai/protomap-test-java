package com.acme.finance.leasing.paymentschedule.slot;

import java.util.List;
import java.util.Locale;

public final class PaymentScheduleRequestPolicies {
    private PaymentScheduleRequestPolicies() {}

    /** Counts how many amounts fit in a budget of 85980.0, in order. */
    public static int paymentScheduleRequestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 85980.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a payment schedule request code in its canonical PSR- form. */
    public static String normalizePaymentScheduleRequestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PSR-")) {
            return clean;
        }
        return String.format("PSR-%s", clean.replace(" ", "-"));
    }
}
