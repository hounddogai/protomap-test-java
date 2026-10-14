package com.acme.finance.spendctl.approvalchain.variance;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class ApprovalChainExceptionPolicies {
    private ApprovalChainExceptionPolicies() {}

    public static double approvalChainExceptionWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.95;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 72780.0, in order. */
    public static int approvalChainExceptionBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 72780.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int approvalChainExceptionSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }

    /** Puts a approval chain exception code in its canonical ACE- form. */
    public static String normalizeApprovalChainExceptionCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ACE-")) {
            return clean;
        }
        return String.format("ACE-%s", clean.replace(" ", "-"));
    }
}
