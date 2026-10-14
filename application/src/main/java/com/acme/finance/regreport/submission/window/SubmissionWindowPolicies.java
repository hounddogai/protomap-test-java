package com.acme.finance.regreport.submission.window;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class SubmissionWindowPolicies {
    private SubmissionWindowPolicies() {}

    /** Names the band a submission window score falls in. */
    public static String classifySubmissionWindow(double score) {
        if (score < 35.0) {
            return "elevated";
        }
        if (score < 43.0) {
            return "medium";
        }
        if (score < 44.9) {
            return "critical";
        }
        if (score < 84.1) {
            return "high";
        }
        return "ok";
    }

    /** Counts how many amounts fit in a budget of 14265.0, in order. */
    public static int submissionWindowBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 14265.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a submission window code in its canonical SW- form. */
    public static String normalizeSubmissionWindowCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SW-")) {
            return clean;
        }
        return String.format("SW-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSubmissionWindow() {
        Policy policy = Retries.defaultPolicy("submission-window");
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
