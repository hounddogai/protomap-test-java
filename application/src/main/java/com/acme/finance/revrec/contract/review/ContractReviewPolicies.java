package com.acme.finance.revrec.contract.review;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class ContractReviewPolicies {
    private ContractReviewPolicies() {}

    /** Names the band a contract review score falls in. */
    public static String classifyContractReview(double score) {
        if (score < 11.3) {
            return "watch";
        }
        if (score < 34.1) {
            return "elevated";
        }
        if (score < 45.7) {
            return "medium";
        }
        return "critical";
    }

    public static int contractReviewSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeContractReview() {
        Policy policy = Retries.defaultPolicy("contract-review");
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

    /** Puts a contract review code in its canonical CR- form. */
    public static String normalizeContractReviewCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CR-")) {
            return clean;
        }
        return String.format("CR-%s", clean.replace(" ", "-"));
    }
}
