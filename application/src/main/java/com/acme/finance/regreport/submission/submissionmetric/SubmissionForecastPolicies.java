package com.acme.finance.regreport.submission.submissionmetric;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class SubmissionForecastPolicies {
    private SubmissionForecastPolicies() {}

    /** Puts a submission forecast code in its canonical SF- form. */
    public static String normalizeSubmissionForecastCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SF-")) {
            return clean;
        }
        return String.format("SF-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSubmissionForecast() {
        Policy policy = Retries.defaultPolicy("submission-forecast");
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
}
