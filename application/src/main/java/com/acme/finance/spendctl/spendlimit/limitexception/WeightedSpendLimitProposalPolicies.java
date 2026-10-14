package com.acme.finance.spendctl.spendlimit.limitexception;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class WeightedSpendLimitProposalPolicies {
    private WeightedSpendLimitProposalPolicies() {}

    public static int weightedSpendLimitProposalSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeWeightedSpendLimitProposal() {
        Policy policy = Retries.defaultPolicy("weighted-spend-limit-proposal");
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

    /** Puts a weighted spend limit proposal code in its canonical WSLP- form. */
    public static String normalizeWeightedSpendLimitProposalCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WSLP-")) {
            return clean;
        }
        return String.format("WSLP-%s", clean.replace(" ", "-"));
    }

    /** Names the band a weighted spend limit proposal score falls in. */
    public static String classifyWeightedSpendLimitProposal(double score) {
        if (score < 15.8) {
            return "minimal";
        }
        if (score < 46.7) {
            return "watch";
        }
        if (score < 60.6) {
            return "critical";
        }
        if (score < 99.4) {
            return "elevated";
        }
        return "ok";
    }
}
