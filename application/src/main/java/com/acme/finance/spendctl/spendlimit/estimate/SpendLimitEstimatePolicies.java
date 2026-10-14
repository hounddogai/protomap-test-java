package com.acme.finance.spendctl.spendlimit.estimate;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class SpendLimitEstimatePolicies {
    private SpendLimitEstimatePolicies() {}

    /** Puts a spend limit estimate code in its canonical SLE- form. */
    public static String normalizeSpendLimitEstimateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SLE-")) {
            return clean;
        }
        return String.format("SLE-%s", clean.replace(" ", "-"));
    }

    /** Names the band a spend limit estimate score falls in. */
    public static String classifySpendLimitEstimate(double score) {
        if (score < 29.2) {
            return "elevated";
        }
        if (score < 81.2) {
            return "watch";
        }
        return "ok";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSpendLimitEstimate() {
        Policy policy = Retries.defaultPolicy("spend-limit-estimate");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 1);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
