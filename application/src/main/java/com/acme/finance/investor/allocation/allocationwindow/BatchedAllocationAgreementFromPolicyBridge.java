package com.acme.finance.investor.allocation.allocationwindow;

import com.acme.finance.investor.nav.rule.StrictNavPolicy;
import com.acme.finance.investor.nav.rule.StrictNavPolicyPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedAllocationAgreementFromPolicyBridge {
    private BatchedAllocationAgreementFromPolicyBridge() {}

    public static Map<String, Double> summarizeStrictNavPoliciesForAgreement(List<StrictNavPolicy> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictNavPolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedAllocationAgreement> deriveBatchedAllocationAgreementsFromPolicy(List<StrictNavPolicy> items) {
        List<BatchedAllocationAgreement> out = new ArrayList<>();
        for (StrictNavPolicy item : items) {
            BatchedAllocationAgreement derived = BatchedAllocationAgreements.newBatchedAllocationAgreement(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchBatchedAllocationAgreement(BatchedAllocationAgreement item) {
        return StrictNavPolicyPolicies.strictNavPolicyBucket(item.netLoad());
    }
}
