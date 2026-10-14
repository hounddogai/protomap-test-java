package com.acme.finance.regreport.submission.submissionrequest;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class SubmissionPreferencePolicies {
    private SubmissionPreferencePolicies() {}

    /** Names the band a submission preference score falls in. */
    public static String classifySubmissionPreference(double score) {
        if (score < 45.8) {
            return "medium";
        }
        if (score < 72.3) {
            return "minimal";
        }
        return "elevated";
    }

    /** Puts a submission preference code in its canonical SP- form. */
    public static String normalizeSubmissionPreferenceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SP-")) {
            return clean;
        }
        return String.format("SP-%s", clean.replace(" ", "-"));
    }

    public static String submissionPreferenceBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
