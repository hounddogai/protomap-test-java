package com.acme.finance.spendctl.purchasecard.claim;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class ManualPurchaseCardTemplatePolicies {
    private ManualPurchaseCardTemplatePolicies() {}

    public static String manualPurchaseCardTemplateBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Names the band a manual purchase card template score falls in. */
    public static String classifyManualPurchaseCardTemplate(double score) {
        if (score < 26.6) {
            return "watch";
        }
        if (score < 59.1) {
            return "elevated";
        }
        if (score < 89.1) {
            return "critical";
        }
        if (score < 94.9) {
            return "low";
        }
        return "medium";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeManualPurchaseCardTemplate() {
        Policy policy = Retries.defaultPolicy("manual-purchase-card-template");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static int manualPurchaseCardTemplateSpan(int start, int end) {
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
