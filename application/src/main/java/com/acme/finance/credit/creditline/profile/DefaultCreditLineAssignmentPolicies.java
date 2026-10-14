package com.acme.finance.credit.creditline.profile;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class DefaultCreditLineAssignmentPolicies {
    private DefaultCreditLineAssignmentPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDefaultCreditLineAssignment() {
        Policy policy = Retries.defaultPolicy("default-credit-line-assignment");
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

    /** Puts a default credit line assignment code in its canonical DCLA- form. */
    public static String normalizeDefaultCreditLineAssignmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DCLA-")) {
            return clean;
        }
        return String.format("DCLA-%s", clean.replace(" ", "-"));
    }

    public static double defaultCreditLineAssignmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.3;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
