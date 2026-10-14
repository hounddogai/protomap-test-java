package com.acme.finance.credit.exposure.budget;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class PendingExposureBudgetPolicies {
    private PendingExposureBudgetPolicies() {}

    /** Names the band a pending exposure budget score falls in. */
    public static String classifyPendingExposureBudget(double score) {
        if (score < 16.8) {
            return "high";
        }
        if (score < 25.1) {
            return "ok";
        }
        if (score < 42.8) {
            return "watch";
        }
        return "medium";
    }

    /** Puts a pending exposure budget code in its canonical PEB- form. */
    public static String normalizePendingExposureBudgetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PEB-")) {
            return clean;
        }
        return String.format("PEB-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePendingExposureBudget() {
        Policy policy = Retries.defaultPolicy("pending-exposure-budget");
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
}
