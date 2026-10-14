package com.acme.finance.spendctl.approvalchain.threshold;

import java.util.Locale;

public final class AdaptiveApprovalChainThresholdPolicies {
    private AdaptiveApprovalChainThresholdPolicies() {}

    public static int adaptiveApprovalChainThresholdSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    /** Puts a adaptive approval chain threshold code in its canonical AACT- form. */
    public static String normalizeAdaptiveApprovalChainThresholdCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AACT-")) {
            return clean;
        }
        return String.format("AACT-%s", clean.replace(" ", "-"));
    }
}
