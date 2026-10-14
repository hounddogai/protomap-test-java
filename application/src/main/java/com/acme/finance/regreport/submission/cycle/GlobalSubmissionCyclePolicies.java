package com.acme.finance.regreport.submission.cycle;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class GlobalSubmissionCyclePolicies {
    private GlobalSubmissionCyclePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalSubmissionCycle() {
        Policy policy = Retries.defaultPolicy("global-submission-cycle");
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

    /** Counts how many amounts fit in a budget of 11972.0, in order. */
    public static int globalSubmissionCycleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 11972.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a global submission cycle code in its canonical GSC- form. */
    public static String normalizeGlobalSubmissionCycleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("GSC-")) {
            return clean;
        }
        return String.format("GSC-%s", clean.replace(" ", "-"));
    }

    public static int globalSubmissionCycleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }
}
