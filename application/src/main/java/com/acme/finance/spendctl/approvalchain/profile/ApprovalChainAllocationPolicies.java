package com.acme.finance.spendctl.approvalchain.profile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainAllocationPolicies {
    private ApprovalChainAllocationPolicies() {}

    /** Names the band a approval chain allocation score falls in. */
    public static String classifyApprovalChainAllocation(double score) {
        if (score < 1.3) {
            return "critical";
        }
        if (score < 55.0) {
            return "medium";
        }
        if (score < 61.0) {
            return "high";
        }
        return "elevated";
    }

    public static List<String> mergeApprovalChainAllocationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int approvalChainAllocationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeApprovalChainAllocation() {
        Policy policy = Retries.defaultPolicy("approval-chain-allocation");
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
}
