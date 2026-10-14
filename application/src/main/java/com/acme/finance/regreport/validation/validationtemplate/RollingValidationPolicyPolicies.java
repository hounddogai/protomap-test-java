package com.acme.finance.regreport.validation.validationtemplate;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class RollingValidationPolicyPolicies {
    private RollingValidationPolicyPolicies() {}

    /** Puts a rolling validation policy code in its canonical RVP- form. */
    public static String normalizeRollingValidationPolicyCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RVP-")) {
            return clean;
        }
        return String.format("RVP-%s", clean.replace(" ", "-"));
    }

    /** Names the band a rolling validation policy score falls in. */
    public static String classifyRollingValidationPolicy(double score) {
        if (score < 24.9) {
            return "critical";
        }
        if (score < 96.4) {
            return "minimal";
        }
        return "elevated";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRollingValidationPolicy() {
        Policy policy = Retries.defaultPolicy("rolling-validation-policy");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static int rollingValidationPolicySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }
}
