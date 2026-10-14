package com.acme.finance.leasing.paymentschedule.baseline;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class WeightedPaymentScheduleCheckpointPolicies {
    private WeightedPaymentScheduleCheckpointPolicies() {}

    /** Puts a weighted payment schedule checkpoint code in its canonical WPSC- form. */
    public static String normalizeWeightedPaymentScheduleCheckpointCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WPSC-")) {
            return clean;
        }
        return String.format("WPSC-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeWeightedPaymentScheduleCheckpoint() {
        Policy policy = Retries.defaultPolicy("weighted-payment-schedule-checkpoint");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 4);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Names the band a weighted payment schedule checkpoint score falls in. */
    public static String classifyWeightedPaymentScheduleCheckpoint(double score) {
        if (score < 34.6) {
            return "ok";
        }
        if (score < 74.4) {
            return "minimal";
        }
        if (score < 96.1) {
            return "watch";
        }
        return "medium";
    }
}
