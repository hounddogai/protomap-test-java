package com.acme.finance.spendctl.approvalchain.snapshot;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class PendingApprovalChainReviewPolicies {
    private PendingApprovalChainReviewPolicies() {}

    public static int pendingApprovalChainReviewSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    /** Puts a pending approval chain review code in its canonical PACR- form. */
    public static String normalizePendingApprovalChainReviewCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PACR-")) {
            return clean;
        }
        return String.format("PACR-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePendingApprovalChainReview() {
        Policy policy = Retries.defaultPolicy("pending-approval-chain-review");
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

    /** Names the band a pending approval chain review score falls in. */
    public static String classifyPendingApprovalChainReview(double score) {
        if (score < 43.5) {
            return "ok";
        }
        if (score < 90.2) {
            return "medium";
        }
        return "minimal";
    }
}
