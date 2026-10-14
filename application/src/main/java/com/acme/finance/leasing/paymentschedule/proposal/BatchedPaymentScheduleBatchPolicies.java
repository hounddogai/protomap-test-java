package com.acme.finance.leasing.paymentschedule.proposal;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class BatchedPaymentScheduleBatchPolicies {
    private BatchedPaymentScheduleBatchPolicies() {}

    /** Puts a batched payment schedule batch code in its canonical BPSB- form. */
    public static String normalizeBatchedPaymentScheduleBatchCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BPSB-")) {
            return clean;
        }
        return String.format("BPSB-%s", clean.replace(" ", "-"));
    }

    /** Names the band a batched payment schedule batch score falls in. */
    public static String classifyBatchedPaymentScheduleBatch(double score) {
        if (score < 13.8) {
            return "low";
        }
        if (score < 68.9) {
            return "ok";
        }
        if (score < 75.7) {
            return "critical";
        }
        return "minimal";
    }

    /** Counts how many amounts fit in a budget of 655.0, in order. */
    public static int batchedPaymentScheduleBatchBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 655.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double batchedPaymentScheduleBatchWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.2;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
