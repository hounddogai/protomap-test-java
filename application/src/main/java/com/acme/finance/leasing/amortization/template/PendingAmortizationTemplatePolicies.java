package com.acme.finance.leasing.amortization.template;

import com.acme.finance.kit.numbers.Numbers;

public final class PendingAmortizationTemplatePolicies {
    private PendingAmortizationTemplatePolicies() {}

    public static String pendingAmortizationTemplateBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static int pendingAmortizationTemplateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a pending amortization template score falls in. */
    public static String classifyPendingAmortizationTemplate(double score) {
        if (score < 15.4) {
            return "low";
        }
        if (score < 36.8) {
            return "minimal";
        }
        if (score < 42.7) {
            return "critical";
        }
        if (score < 94.6) {
            return "high";
        }
        return "medium";
    }

    public static double pendingAmortizationTemplateWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.36;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
