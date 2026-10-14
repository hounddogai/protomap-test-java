package com.acme.finance.leasing.paymentschedule.request;

import java.util.List;

public final class PaymentScheduleBudgetPolicies {
    private PaymentScheduleBudgetPolicies() {}

    /** Counts how many amounts fit in a budget of 74517.0, in order. */
    public static int paymentScheduleBudgetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 74517.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a payment schedule budget score falls in. */
    public static String classifyPaymentScheduleBudget(double score) {
        if (score < 27.6) {
            return "minimal";
        }
        if (score < 40.6) {
            return "medium";
        }
        return "watch";
    }
}
