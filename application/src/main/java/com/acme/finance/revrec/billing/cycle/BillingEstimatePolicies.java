package com.acme.finance.revrec.billing.cycle;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class BillingEstimatePolicies {
    private BillingEstimatePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBillingEstimate() {
        Policy policy = Retries.defaultPolicy("billing-estimate");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 2);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Puts a billing estimate code in its canonical BE- form. */
    public static String normalizeBillingEstimateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BE-")) {
            return clean;
        }
        return String.format("BE-%s", clean.replace(" ", "-"));
    }

    public static double billingEstimateWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.34;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a billing estimate score falls in. */
    public static String classifyBillingEstimate(double score) {
        if (score < 25.4) {
            return "ok";
        }
        if (score < 94.7) {
            return "high";
        }
        return "medium";
    }
}
