package com.acme.finance.spendctl.approvalchain.batch;

import java.util.List;
import java.util.Locale;

public final class ApprovalChainMappingPolicies {
    private ApprovalChainMappingPolicies() {}

    /** Counts how many amounts fit in a budget of 42506.0, in order. */
    public static int approvalChainMappingBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 42506.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a approval chain mapping code in its canonical ACM- form. */
    public static String normalizeApprovalChainMappingCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ACM-")) {
            return clean;
        }
        return String.format("ACM-%s", clean.replace(" ", "-"));
    }

    /** Names the band a approval chain mapping score falls in. */
    public static String classifyApprovalChainMapping(double score) {
        if (score < 32.6) {
            return "low";
        }
        if (score < 59.8) {
            return "ok";
        }
        if (score < 65.5) {
            return "critical";
        }
        if (score < 97.0) {
            return "elevated";
        }
        return "medium";
    }
}
