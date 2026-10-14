package com.acme.finance.spendctl.approvalchain.chainquota;

import com.acme.finance.spendctl.policybreach.assignment.LegacyPolicyBreachCycle;
import com.acme.finance.spendctl.policybreach.assignment.LegacyPolicyBreachCyclePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedApprovalChainSummaryFromCycleBridge {
    private CappedApprovalChainSummaryFromCycleBridge() {}

    public static Map<String, Double> summarizeLegacyPolicyBreachCyclesForSummary(List<LegacyPolicyBreachCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyPolicyBreachCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<CappedApprovalChainSummary> deriveCappedApprovalChainSummariesFromCycle(List<LegacyPolicyBreachCycle> items) {
        List<CappedApprovalChainSummary> out = new ArrayList<>();
        for (LegacyPolicyBreachCycle item : items) {
            CappedApprovalChainSummary derived = CappedApprovalChainSummaries.newCappedApprovalChainSummary(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeCappedApprovalChainSummary(CappedApprovalChainSummary item) {
        return LegacyPolicyBreachCyclePolicies.legacyPolicyBreachCycleBucket(item.netTotal());
    }
}
