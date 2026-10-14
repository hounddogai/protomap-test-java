package com.acme.finance.spendctl.approvalchain.chainassignment;

import java.util.Locale;

public final class ApprovalChainPolicyPolicies {
    private ApprovalChainPolicyPolicies() {}

    public static int approvalChainPolicySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    /** Puts a approval chain policy code in its canonical ACP- form. */
    public static String normalizeApprovalChainPolicyCode(String code) {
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
