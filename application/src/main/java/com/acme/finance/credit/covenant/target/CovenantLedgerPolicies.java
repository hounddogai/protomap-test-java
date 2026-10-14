package com.acme.finance.credit.covenant.target;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class CovenantLedgerPolicies {
    private CovenantLedgerPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCovenantLedger() {
        Policy policy = Retries.defaultPolicy("covenant-ledger");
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

    /** Puts a covenant ledger code in its canonical CL- form. */
    public static String normalizeCovenantLedgerCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CL-")) {
            return clean;
        }
        return String.format("CL-%s", clean.replace(" ", "-"));
    }

    /** Names the band a covenant ledger score falls in. */
    public static String classifyCovenantLedger(double score) {
        if (score < 29.0) {
            return "minimal";
        }
        if (score < 52.6) {
            return "watch";
        }
        if (score < 68.3) {
            return "elevated";
        }
        return "low";
    }

    public static int covenantLedgerSpan(int start, int end) {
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
