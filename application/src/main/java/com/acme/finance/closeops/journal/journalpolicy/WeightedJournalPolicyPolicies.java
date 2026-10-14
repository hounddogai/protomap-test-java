package com.acme.finance.closeops.journal.journalpolicy;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class WeightedJournalPolicyPolicies {
    private WeightedJournalPolicyPolicies() {}

    /** Puts a weighted journal policy code in its canonical WJP- form. */
    public static String normalizeWeightedJournalPolicyCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WJP-")) {
            return clean;
        }
        return String.format("WJP-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeWeightedJournalPolicy() {
        Policy policy = Retries.defaultPolicy("weighted-journal-policy");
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
}
