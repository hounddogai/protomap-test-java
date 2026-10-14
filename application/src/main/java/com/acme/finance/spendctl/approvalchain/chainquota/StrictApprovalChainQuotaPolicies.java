package com.acme.finance.spendctl.approvalchain.chainquota;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class StrictApprovalChainQuotaPolicies {
    private StrictApprovalChainQuotaPolicies() {}

    public static List<String> mergeStrictApprovalChainQuotaLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 597.0, in order. */
    public static int strictApprovalChainQuotaBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 597.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStrictApprovalChainQuota() {
        Policy policy = Retries.defaultPolicy("strict-approval-chain-quota");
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

    /** Names the band a strict approval chain quota score falls in. */
    public static String classifyStrictApprovalChainQuota(double score) {
        if (score < 36.3) {
            return "minimal";
        }
        if (score < 87.3) {
            return "watch";
        }
        return "ok";
    }
}
