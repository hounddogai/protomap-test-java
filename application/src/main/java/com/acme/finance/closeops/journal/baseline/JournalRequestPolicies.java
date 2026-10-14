package com.acme.finance.closeops.journal.baseline;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class JournalRequestPolicies {
    private JournalRequestPolicies() {}

    /** Names the band a journal request score falls in. */
    public static String classifyJournalRequest(double score) {
        if (score < 28.3) {
            return "low";
        }
        if (score < 45.8) {
            return "watch";
        }
        if (score < 90.0) {
            return "high";
        }
        return "medium";
    }

    public static int journalRequestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }

    public static double journalRequestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.62;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeJournalRequest() {
        Policy policy = Retries.defaultPolicy("journal-request");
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
}
