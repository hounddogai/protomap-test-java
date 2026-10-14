package com.acme.finance.leasing.paymentschedule.item;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class PaymentScheduleItemPolicies {
    private PaymentScheduleItemPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePaymentScheduleItem() {
        Policy policy = Retries.defaultPolicy("payment-schedule-item");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Puts a payment schedule item code in its canonical PSI- form. */
    public static String normalizePaymentScheduleItemCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PSI-")) {
            return clean;
        }
        return String.format("PSI-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 45537.0, in order. */
    public static int paymentScheduleItemBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 45537.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
