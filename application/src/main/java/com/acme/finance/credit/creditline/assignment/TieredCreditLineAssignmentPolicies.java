package com.acme.finance.credit.creditline.assignment;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class TieredCreditLineAssignmentPolicies {
    private TieredCreditLineAssignmentPolicies() {}

    /** Puts a tiered credit line assignment code in its canonical TCLA- form. */
    public static String normalizeTieredCreditLineAssignmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TCLA-")) {
            return clean;
        }
        return String.format("TCLA-%s", clean.replace(" ", "-"));
    }

    /** Names the band a tiered credit line assignment score falls in. */
    public static String classifyTieredCreditLineAssignment(double score) {
        if (score < 24.8) {
            return "low";
        }
        if (score < 49.4) {
            return "medium";
        }
        return "high";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTieredCreditLineAssignment() {
        Policy policy = Retries.defaultPolicy("tiered-credit-line-assignment");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 2);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
