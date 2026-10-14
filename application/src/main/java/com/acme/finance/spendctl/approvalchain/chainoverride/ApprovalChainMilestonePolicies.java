package com.acme.finance.spendctl.approvalchain.chainoverride;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ApprovalChainMilestonePolicies {
    private ApprovalChainMilestonePolicies() {}

    public static double approvalChainMilestoneWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.8;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a approval chain milestone code in its canonical ACM- form. */
    public static String normalizeApprovalChainMilestoneCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ACM-")) {
            return clean;
        }
        return String.format("ACM-%s", clean.replace(" ", "-"));
    }
}
