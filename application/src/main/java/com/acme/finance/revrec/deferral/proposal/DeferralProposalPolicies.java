package com.acme.finance.revrec.deferral.proposal;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class DeferralProposalPolicies {
    private DeferralProposalPolicies() {}

    public static int deferralProposalSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    public static double deferralProposalWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.46;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDeferralProposal() {
        Policy policy = Retries.defaultPolicy("deferral-proposal");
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

    /** Names the band a deferral proposal score falls in. */
    public static String classifyDeferralProposal(double score) {
        if (score < 20.1) {
            return "minimal";
        }
        if (score < 34.6) {
            return "elevated";
        }
        if (score < 46.4) {
            return "low";
        }
        return "ok";
    }
}
