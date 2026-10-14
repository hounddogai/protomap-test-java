package com.acme.finance.revrec.deferral.slot;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class DeferralSegmentPolicies {
    private DeferralSegmentPolicies() {}

    public static String deferralSegmentBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDeferralSegment() {
        Policy policy = Retries.defaultPolicy("deferral-segment");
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

    /** Names the band a deferral segment score falls in. */
    public static String classifyDeferralSegment(double score) {
        if (score < 6.6) {
            return "high";
        }
        if (score < 28.0) {
            return "elevated";
        }
        if (score < 61.5) {
            return "low";
        }
        if (score < 87.0) {
            return "critical";
        }
        return "watch";
    }

    /** Puts a deferral segment code in its canonical DS- form. */
    public static String normalizeDeferralSegmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DS-")) {
            return clean;
        }
        return String.format("DS-%s", clean.replace(" ", "-"));
    }
}
