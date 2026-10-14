package com.acme.finance.spendctl.approvalchain.recorditem;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ApprovalChainPlanPolicies {
    private ApprovalChainPlanPolicies() {}

    public static double approvalChainPlanWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.63;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int approvalChainPlanSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    /** Puts a approval chain plan code in its canonical ACP- form. */
    public static String normalizeApprovalChainPlanCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ACP-")) {
            return clean;
        }
        return String.format("ACP-%s", clean.replace(" ", "-"));
    }
}
