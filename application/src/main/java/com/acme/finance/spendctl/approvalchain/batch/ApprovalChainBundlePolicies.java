package com.acme.finance.spendctl.approvalchain.batch;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class ApprovalChainBundlePolicies {
    private ApprovalChainBundlePolicies() {}

    /** Puts a approval chain bundle code in its canonical ACB- form. */
    public static String normalizeApprovalChainBundleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ACB-")) {
            return clean;
        }
        return String.format("ACB-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 73681.0, in order. */
    public static int approvalChainBundleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 73681.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double approvalChainBundleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.91;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a approval chain bundle score falls in. */
    public static String classifyApprovalChainBundle(double score) {
        if (score < 16.4) {
            return "minimal";
        }
        if (score < 74.3) {
            return "high";
        }
        return "medium";
    }
}
