package com.acme.finance.closeops.journal.mapping;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class JournalBundlePolicies {
    private JournalBundlePolicies() {}

    /** Names the band a journal bundle score falls in. */
    public static String classifyJournalBundle(double score) {
        if (score < 25.3) {
            return "medium";
        }
        if (score < 69.0) {
            return "elevated";
        }
        return "critical";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeJournalBundle() {
        Policy policy = Retries.defaultPolicy("journal-bundle");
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

    public static String journalBundleBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Puts a journal bundle code in its canonical JB- form. */
    public static String normalizeJournalBundleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("JB-")) {
            return clean;
        }
        return String.format("JB-%s", clean.replace(" ", "-"));
    }
}
