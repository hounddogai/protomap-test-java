package com.acme.finance.cashmgmt.cashposition.positionquota;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class BatchedCashPositionRequestPolicies {
    private BatchedCashPositionRequestPolicies() {}

    public static double batchedCashPositionRequestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.1;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBatchedCashPositionRequest() {
        Policy policy = Retries.defaultPolicy("batched-cash-position-request");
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

    /** Puts a batched cash position request code in its canonical BCPR- form. */
    public static String normalizeBatchedCashPositionRequestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BCPR-")) {
            return clean;
        }
        return String.format("BCPR-%s", clean.replace(" ", "-"));
    }
}
