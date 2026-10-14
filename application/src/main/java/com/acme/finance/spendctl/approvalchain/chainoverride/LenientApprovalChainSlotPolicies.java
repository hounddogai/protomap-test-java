package com.acme.finance.spendctl.approvalchain.chainoverride;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class LenientApprovalChainSlotPolicies {
    private LenientApprovalChainSlotPolicies() {}

    public static double lenientApprovalChainSlotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.82;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a lenient approval chain slot score falls in. */
    public static String classifyLenientApprovalChainSlot(double score) {
        if (score < 6.0) {
            return "medium";
        }
        if (score < 55.2) {
            return "watch";
        }
        if (score < 99.2) {
            return "elevated";
        }
        return "ok";
    }

    /** Puts a lenient approval chain slot code in its canonical LACS- form. */
    public static String normalizeLenientApprovalChainSlotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LACS-")) {
            return clean;
        }
        return String.format("LACS-%s", clean.replace(" ", "-"));
    }

    public static int lenientApprovalChainSlotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }
}
