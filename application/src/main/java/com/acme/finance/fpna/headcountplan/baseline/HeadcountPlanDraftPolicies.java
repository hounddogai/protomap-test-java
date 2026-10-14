package com.acme.finance.fpna.headcountplan.baseline;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class HeadcountPlanDraftPolicies {
    private HeadcountPlanDraftPolicies() {}

    public static String headcountPlanDraftBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static int headcountPlanDraftSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeHeadcountPlanDraft() {
        Policy policy = Retries.defaultPolicy("headcount-plan-draft");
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

    /** Puts a headcount plan draft code in its canonical HPD- form. */
    public static String normalizeHeadcountPlanDraftCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("HPD-")) {
            return clean;
        }
        return String.format("HPD-%s", clean.replace(" ", "-"));
    }
}
