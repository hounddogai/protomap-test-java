package com.acme.finance.revrec.billing.template;

import com.acme.finance.kit.numbers.Numbers;

public final class PendingBillingTemplatePolicies {
    private PendingBillingTemplatePolicies() {}

    public static double pendingBillingTemplateWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.78;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int pendingBillingTemplateSpan(int start, int end) {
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
