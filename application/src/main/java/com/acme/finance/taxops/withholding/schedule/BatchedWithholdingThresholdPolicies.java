package com.acme.finance.taxops.withholding.schedule;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class BatchedWithholdingThresholdPolicies {
    private BatchedWithholdingThresholdPolicies() {}

    public static double batchedWithholdingThresholdWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.26;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int batchedWithholdingThresholdSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBatchedWithholdingThreshold() {
        Policy policy = Retries.defaultPolicy("batched-withholding-threshold");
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

    /** Puts a batched withholding threshold code in its canonical BWT- form. */
    public static String normalizeBatchedWithholdingThresholdCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BWT-")) {
            return clean;
        }
        return String.format("BWT-%s", clean.replace(" ", "-"));
    }
}
