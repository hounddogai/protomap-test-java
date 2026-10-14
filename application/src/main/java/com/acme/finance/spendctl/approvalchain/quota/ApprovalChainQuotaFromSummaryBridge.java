package com.acme.finance.spendctl.approvalchain.quota;

import com.acme.finance.spendctl.approvalchain.summary.ApprovalChainDraftPolicies;
import com.acme.finance.spendctl.approvalchain.summary.StrictApprovalChainSummary;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ApprovalChainQuotaFromSummaryBridge {
    private ApprovalChainQuotaFromSummaryBridge() {}

    public static Map<String, Double> summarizeStrictApprovalChainSummariesForQuota(List<StrictApprovalChainSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictApprovalChainSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ApprovalChainQuota> deriveApprovalChainQuotasFromSummary(List<StrictApprovalChainSummary> items) {
        List<ApprovalChainQuota> out = new ArrayList<>();
        for (StrictApprovalChainSummary item : items) {
            ApprovalChainQuota derived = ApprovalChainQuotas.newApprovalChainQuota(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyApprovalChainQuotaExtra(ApprovalChainQuota item) {
        return ApprovalChainDraftPolicies.approvalChainDraftBucket(item.effectiveVolume());
    }
}
