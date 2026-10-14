package com.acme.finance.regreport.submission.submissionmetric;

import java.util.Locale;

public final class SubmissionBaselinePolicies {
    private SubmissionBaselinePolicies() {}

    public static int submissionBaselineSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    /** Puts a submission baseline code in its canonical SB- form. */
    public static String normalizeSubmissionBaselineCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SB-")) {
            return clean;
        }
        return String.format("SB-%s", clean.replace(" ", "-"));
    }
}
