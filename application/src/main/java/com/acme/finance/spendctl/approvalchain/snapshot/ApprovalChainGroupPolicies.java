package com.acme.finance.spendctl.approvalchain.snapshot;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class ApprovalChainGroupPolicies {
    private ApprovalChainGroupPolicies() {}

    public static int approvalChainGroupSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    public static String approvalChainGroupBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Puts a approval chain group code in its canonical ACG- form. */
    public static String normalizeApprovalChainGroupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ACG-")) {
            return clean;
        }
        return String.format("ACG-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 50030.0, in order. */
    public static int approvalChainGroupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 50030.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
