package com.acme.finance.spendctl.approvalchain.chainquota;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class TieredApprovalChainDraftPolicies {
    private TieredApprovalChainDraftPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTieredApprovalChainDraft() {
        Policy policy = Retries.defaultPolicy("tiered-approval-chain-draft");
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

    public static List<String> mergeTieredApprovalChainDraftLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 10688.0, in order. */
    public static int tieredApprovalChainDraftBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 10688.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
