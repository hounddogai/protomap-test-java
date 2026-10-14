package com.acme.finance.closeops.accrual.score;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class StrictAccrualDraftPolicies {
    private StrictAccrualDraftPolicies() {}

    /** Puts a strict accrual draft code in its canonical SAD- form. */
    public static String normalizeStrictAccrualDraftCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SAD-")) {
            return clean;
        }
        return String.format("SAD-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStrictAccrualDraft() {
        Policy policy = Retries.defaultPolicy("strict-accrual-draft");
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

    /** Names the band a strict accrual draft score falls in. */
    public static String classifyStrictAccrualDraft(double score) {
        if (score < 6.7) {
            return "high";
        }
        if (score < 25.4) {
            return "critical";
        }
        if (score < 47.9) {
            return "ok";
        }
        return "medium";
    }
}
