package com.acme.finance.spendctl.approvalchain.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class BatchedApprovalChainCyclePolicies {
    private BatchedApprovalChainCyclePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBatchedApprovalChainCycle() {
        Policy policy = Retries.defaultPolicy("batched-approval-chain-cycle");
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

    /** Names the band a batched approval chain cycle score falls in. */
    public static String classifyBatchedApprovalChainCycle(double score) {
        if (score < 64.9) {
            return "watch";
        }
        if (score < 76.9) {
            return "low";
        }
        if (score < 88.3) {
            return "elevated";
        }
        return "ok";
    }

    public static List<String> mergeBatchedApprovalChainCycleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String batchedApprovalChainCycleBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
