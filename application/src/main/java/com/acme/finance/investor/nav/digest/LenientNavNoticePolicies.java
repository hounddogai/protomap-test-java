package com.acme.finance.investor.nav.digest;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class LenientNavNoticePolicies {
    private LenientNavNoticePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLenientNavNotice() {
        Policy policy = Retries.defaultPolicy("lenient-nav-notice");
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

    /** Names the band a lenient nav notice score falls in. */
    public static String classifyLenientNavNotice(double score) {
        if (score < 47.6) {
            return "medium";
        }
        if (score < 49.6) {
            return "watch";
        }
        if (score < 60.5) {
            return "minimal";
        }
        if (score < 68.1) {
            return "low";
        }
        return "critical";
    }

    public static String lenientNavNoticeBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
