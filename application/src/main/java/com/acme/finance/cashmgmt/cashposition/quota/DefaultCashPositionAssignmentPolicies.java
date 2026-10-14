package com.acme.finance.cashmgmt.cashposition.quota;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class DefaultCashPositionAssignmentPolicies {
    private DefaultCashPositionAssignmentPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDefaultCashPositionAssignment() {
        Policy policy = Retries.defaultPolicy("default-cash-position-assignment");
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

    /** Puts a default cash position assignment code in its canonical DCPA- form. */
    public static String normalizeDefaultCashPositionAssignmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DCPA-")) {
            return clean;
        }
        return String.format("DCPA-%s", clean.replace(" ", "-"));
    }

    public static double defaultCashPositionAssignmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.92;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
