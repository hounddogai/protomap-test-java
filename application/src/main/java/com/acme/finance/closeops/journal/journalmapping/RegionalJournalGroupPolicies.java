package com.acme.finance.closeops.journal.journalmapping;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class RegionalJournalGroupPolicies {
    private RegionalJournalGroupPolicies() {}

    /** Puts a regional journal group code in its canonical RJG- form. */
    public static String normalizeRegionalJournalGroupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RJG-")) {
            return clean;
        }
        return String.format("RJG-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRegionalJournalGroup() {
        Policy policy = Retries.defaultPolicy("regional-journal-group");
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

    public static int regionalJournalGroupSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }
}
