package com.acme.finance.spendctl.approvalchain.overrideitem;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ScheduledApprovalChainOverridePolicies {
    private ScheduledApprovalChainOverridePolicies() {}

    public static double scheduledApprovalChainOverrideWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.17;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a scheduled approval chain override code in its canonical SACO- form. */
    public static String normalizeScheduledApprovalChainOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SACO-")) {
            return clean;
        }
        return String.format("SACO-%s", clean.replace(" ", "-"));
    }

    /** Names the band a scheduled approval chain override score falls in. */
    public static String classifyScheduledApprovalChainOverride(double score) {
        if (score < 43.5) {
            return "watch";
        }
        if (score < 69.8) {
            return "ok";
        }
        if (score < 96.5) {
            return "low";
        }
        return "elevated";
    }

    public static int scheduledApprovalChainOverrideSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }
}
