package com.acme.finance.closeops.journal.preference;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class FallbackJournalPolicyPolicies {
    private FallbackJournalPolicyPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackJournalPolicy() {
        Policy policy = Retries.defaultPolicy("fallback-journal-policy");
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

    public static int fallbackJournalPolicySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }
}
