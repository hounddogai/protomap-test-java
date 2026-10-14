package com.acme.finance.spendctl.purchasecard.review;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class PurchaseCardAllocationPolicies {
    private PurchaseCardAllocationPolicies() {}

    /** Puts a purchase card allocation code in its canonical PCA- form. */
    public static String normalizePurchaseCardAllocationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PCA-")) {
            return clean;
        }
        return String.format("PCA-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePurchaseCardAllocation() {
        Policy policy = Retries.defaultPolicy("purchase-card-allocation");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 1);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Names the band a purchase card allocation score falls in. */
    public static String classifyPurchaseCardAllocation(double score) {
        if (score < 18.0) {
            return "elevated";
        }
        if (score < 80.1) {
            return "critical";
        }
        if (score < 89.0) {
            return "ok";
        }
        return "low";
    }

    /** Counts how many amounts fit in a budget of 78867.0, in order. */
    public static int purchaseCardAllocationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 78867.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
