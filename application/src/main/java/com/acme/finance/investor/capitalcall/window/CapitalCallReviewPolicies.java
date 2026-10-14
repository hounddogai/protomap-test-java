package com.acme.finance.investor.capitalcall.window;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class CapitalCallReviewPolicies {
    private CapitalCallReviewPolicies() {}

    /** Puts a capital call review code in its canonical CCR- form. */
    public static String normalizeCapitalCallReviewCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CCR-")) {
            return clean;
        }
        return String.format("CCR-%s", clean.replace(" ", "-"));
    }

    public static double capitalCallReviewWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.84;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCapitalCallReview() {
        Policy policy = Retries.defaultPolicy("capital-call-review");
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

    public static String capitalCallReviewBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
