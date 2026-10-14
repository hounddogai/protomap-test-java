package com.acme.finance.closeops.consolidation.consolidationrule;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class PrimaryConsolidationDraftPolicies {
    private PrimaryConsolidationDraftPolicies() {}

    /** Names the band a primary consolidation draft score falls in. */
    public static String classifyPrimaryConsolidationDraft(double score) {
        if (score < 78.0) {
            return "critical";
        }
        if (score < 88.7) {
            return "high";
        }
        if (score < 96.2) {
            return "ok";
        }
        return "minimal";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePrimaryConsolidationDraft() {
        Policy policy = Retries.defaultPolicy("primary-consolidation-draft");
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

    /** Puts a primary consolidation draft code in its canonical PCD- form. */
    public static String normalizePrimaryConsolidationDraftCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PCD-")) {
            return clean;
        }
        return String.format("PCD-%s", clean.replace(" ", "-"));
    }

    public static int primaryConsolidationDraftSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }
}
