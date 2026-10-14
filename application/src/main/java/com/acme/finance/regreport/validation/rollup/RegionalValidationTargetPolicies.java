package com.acme.finance.regreport.validation.rollup;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class RegionalValidationTargetPolicies {
    private RegionalValidationTargetPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRegionalValidationTarget() {
        Policy policy = Retries.defaultPolicy("regional-validation-target");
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

    public static int regionalValidationTargetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    public static String regionalValidationTargetBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Puts a regional validation target code in its canonical RVT- form. */
    public static String normalizeRegionalValidationTargetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RVT-")) {
            return clean;
        }
        return String.format("RVT-%s", clean.replace(" ", "-"));
    }
}
