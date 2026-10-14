package com.acme.finance.spendctl.approvalchain.window;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class AdaptiveApprovalChainBudgetPolicies {
    private AdaptiveApprovalChainBudgetPolicies() {}

    /** Names the band a adaptive approval chain budget score falls in. */
    public static String classifyAdaptiveApprovalChainBudget(double score) {
        if (score < 35.4) {
            return "minimal";
        }
        if (score < 57.5) {
            return "critical";
        }
        return "watch";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAdaptiveApprovalChainBudget() {
        Policy policy = Retries.defaultPolicy("adaptive-approval-chain-budget");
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

    public static List<String> mergeAdaptiveApprovalChainBudgetLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String adaptiveApprovalChainBudgetBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
