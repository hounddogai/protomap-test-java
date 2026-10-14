package com.acme.finance.closeops.journal.metric;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class JournalDraftPolicies {
    private JournalDraftPolicies() {}

    public static int journalDraftSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    /** Puts a journal draft code in its canonical JD- form. */
    public static String normalizeJournalDraftCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("JD-")) {
            return clean;
        }
        return String.format("JD-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeJournalDraft() {
        Policy policy = Retries.defaultPolicy("journal-draft");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 2);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
