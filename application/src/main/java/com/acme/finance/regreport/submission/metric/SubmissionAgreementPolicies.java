package com.acme.finance.regreport.submission.metric;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class SubmissionAgreementPolicies {
    private SubmissionAgreementPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSubmissionAgreement() {
        Policy policy = Retries.defaultPolicy("submission-agreement");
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

    /** Names the band a submission agreement score falls in. */
    public static String classifySubmissionAgreement(double score) {
        if (score < 65.7) {
            return "ok";
        }
        if (score < 75.2) {
            return "minimal";
        }
        return "high";
    }

    public static double submissionAgreementWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.71;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a submission agreement code in its canonical SA- form. */
    public static String normalizeSubmissionAgreementCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SA-")) {
            return clean;
        }
        return String.format("SA-%s", clean.replace(" ", "-"));
    }
}
