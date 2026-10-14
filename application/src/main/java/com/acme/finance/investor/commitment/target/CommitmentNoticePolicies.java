package com.acme.finance.investor.commitment.target;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class CommitmentNoticePolicies {
    private CommitmentNoticePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCommitmentNotice() {
        Policy policy = Retries.defaultPolicy("commitment-notice");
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

    /** Names the band a commitment notice score falls in. */
    public static String classifyCommitmentNotice(double score) {
        if (score < 5.9) {
            return "minimal";
        }
        if (score < 49.8) {
            return "low";
        }
        if (score < 81.2) {
            return "medium";
        }
        return "elevated";
    }

    /** Puts a commitment notice code in its canonical CN- form. */
    public static String normalizeCommitmentNoticeCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CN-")) {
            return clean;
        }
        return String.format("CN-%s", clean.replace(" ", "-"));
    }
}
