package com.acme.finance.leasing.paymentschedule.schedulerequest;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class PendingPaymentScheduleRequestPolicies {
    private PendingPaymentScheduleRequestPolicies() {}

    public static String pendingPaymentScheduleRequestBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Counts how many amounts fit in a budget of 94207.0, in order. */
    public static int pendingPaymentScheduleRequestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 94207.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a pending payment schedule request code in its canonical PPSR- form. */
    public static String normalizePendingPaymentScheduleRequestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PPSR-")) {
            return clean;
        }
        return String.format("PPSR-%s", clean.replace(" ", "-"));
    }
}
