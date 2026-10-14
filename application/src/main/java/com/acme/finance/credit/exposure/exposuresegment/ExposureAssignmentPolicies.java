package com.acme.finance.credit.exposure.exposuresegment;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class ExposureAssignmentPolicies {
    private ExposureAssignmentPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeExposureAssignment() {
        Policy policy = Retries.defaultPolicy("exposure-assignment");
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

    /** Puts a exposure assignment code in its canonical EA- form. */
    public static String normalizeExposureAssignmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("EA-")) {
            return clean;
        }
        return String.format("EA-%s", clean.replace(" ", "-"));
    }

    public static String exposureAssignmentBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static int exposureAssignmentSpan(int start, int end) {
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
