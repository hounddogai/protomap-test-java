package com.acme.finance.spendctl.approvalchain.quota;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainQuotaPolicies {
    private ApprovalChainQuotaPolicies() {}

    /** Names the band a approval chain quota score falls in. */
    public static String classifyApprovalChainQuota(double score) {
        if (score < 38.0) {
            return "minimal";
        }
        if (score < 82.7) {
            return "critical";
        }
        return "ok";
    }

    public static double approvalChainQuotaWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.32;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeApprovalChainQuotaLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeApprovalChainQuota() {
        Policy policy = Retries.defaultPolicy("approval-chain-quota");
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
}
