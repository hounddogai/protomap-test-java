package com.acme.finance.spendctl.approvalchain.recorditem;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class LegacyApprovalChainSegmentPolicies {
    private LegacyApprovalChainSegmentPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLegacyApprovalChainSegment() {
        Policy policy = Retries.defaultPolicy("legacy-approval-chain-segment");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 2);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static int legacyApprovalChainSegmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }

    /** Names the band a legacy approval chain segment score falls in. */
    public static String classifyLegacyApprovalChainSegment(double score) {
        if (score < 7.6) {
            return "minimal";
        }
        if (score < 39.1) {
            return "watch";
        }
        if (score < 57.3) {
            return "high";
        }
        if (score < 88.7) {
            return "low";
        }
        return "medium";
    }

    public static String legacyApprovalChainSegmentBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
