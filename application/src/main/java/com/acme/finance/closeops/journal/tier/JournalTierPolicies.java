package com.acme.finance.closeops.journal.tier;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class JournalTierPolicies {
    private JournalTierPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeJournalTier() {
        Policy policy = Retries.defaultPolicy("journal-tier");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 4);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Puts a journal tier code in its canonical JT- form. */
    public static String normalizeJournalTierCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("JT-")) {
            return clean;
        }
        return String.format("JT-%s", clean.replace(" ", "-"));
    }

    /** Names the band a journal tier score falls in. */
    public static String classifyJournalTier(double score) {
        if (score < 37.8) {
            return "high";
        }
        if (score < 81.3) {
            return "watch";
        }
        return "elevated";
    }
}
