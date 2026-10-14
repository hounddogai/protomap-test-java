package com.acme.finance.regreport.submission.window;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class SubmissionExceptionPolicies {
    private SubmissionExceptionPolicies() {}

    /** Puts a submission exception code in its canonical SE- form. */
    public static String normalizeSubmissionExceptionCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SE-")) {
            return clean;
        }
        return String.format("SE-%s", clean.replace(" ", "-"));
    }

    public static String submissionExceptionBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
