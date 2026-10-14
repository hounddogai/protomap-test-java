package com.acme.finance.leasing.paymentschedule.scheduleitem;

import java.util.List;
import java.util.Locale;

public final class PaymentScheduleProposalPolicies {
    private PaymentScheduleProposalPolicies() {}

    /** Counts how many amounts fit in a budget of 71596.0, in order. */
    public static int paymentScheduleProposalBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 71596.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a payment schedule proposal code in its canonical PSP- form. */
    public static String normalizePaymentScheduleProposalCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PSP-")) {
            return clean;
        }
        return String.format("PSP-%s", clean.replace(" ", "-"));
    }
}
