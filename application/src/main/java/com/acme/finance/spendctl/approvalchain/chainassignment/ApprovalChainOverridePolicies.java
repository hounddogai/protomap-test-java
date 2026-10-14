package com.acme.finance.spendctl.approvalchain.chainassignment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class ApprovalChainOverridePolicies {
    private ApprovalChainOverridePolicies() {}

    public static String approvalChainOverrideBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Counts how many amounts fit in a budget of 91252.0, in order. */
    public static int approvalChainOverrideBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 91252.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a approval chain override code in its canonical ACO- form. */
    public static String normalizeApprovalChainOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ACO-")) {
            return clean;
        }
        return String.format("ACO-%s", clean.replace(" ", "-"));
    }
}
