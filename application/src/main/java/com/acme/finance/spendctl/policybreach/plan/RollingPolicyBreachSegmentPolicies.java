package com.acme.finance.spendctl.policybreach.plan;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class RollingPolicyBreachSegmentPolicies {
    private RollingPolicyBreachSegmentPolicies() {}

    /** Puts a rolling policy breach segment code in its canonical RPBS- form. */
    public static String normalizeRollingPolicyBreachSegmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RPBS-")) {
            return clean;
        }
        return String.format("RPBS-%s", clean.replace(" ", "-"));
    }

    public static String rollingPolicyBreachSegmentBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static int rollingPolicyBreachSegmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }
}
