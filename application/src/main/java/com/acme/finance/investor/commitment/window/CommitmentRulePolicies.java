package com.acme.finance.investor.commitment.window;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class CommitmentRulePolicies {
    private CommitmentRulePolicies() {}

    public static int commitmentRuleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }

    /** Names the band a commitment rule score falls in. */
    public static String classifyCommitmentRule(double score) {
        if (score < 10.1) {
            return "watch";
        }
        if (score < 66.4) {
            return "minimal";
        }
        return "high";
    }

    public static List<String> mergeCommitmentRuleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCommitmentRule() {
        Policy policy = Retries.defaultPolicy("commitment-rule");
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
}
