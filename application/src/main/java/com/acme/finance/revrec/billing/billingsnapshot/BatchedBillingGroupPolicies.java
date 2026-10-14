package com.acme.finance.revrec.billing.billingsnapshot;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class BatchedBillingGroupPolicies {
    private BatchedBillingGroupPolicies() {}

    public static double batchedBillingGroupWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.69;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a batched billing group code in its canonical BBG- form. */
    public static String normalizeBatchedBillingGroupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BBG-")) {
            return clean;
        }
        return String.format("BBG-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 87426.0, in order. */
    public static int batchedBillingGroupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 87426.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
