package com.acme.finance.regreport.submission.digest;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class SubmissionDigestPolicies {
    private SubmissionDigestPolicies() {}

    public static int submissionDigestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    /** Puts a submission digest code in its canonical SD- form. */
    public static String normalizeSubmissionDigestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SD-")) {
            return clean;
        }
        return String.format("SD-%s", clean.replace(" ", "-"));
    }

    public static String submissionDigestBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
