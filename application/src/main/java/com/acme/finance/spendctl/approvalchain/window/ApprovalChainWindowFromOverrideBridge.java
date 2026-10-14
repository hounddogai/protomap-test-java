package com.acme.finance.spendctl.approvalchain.window;

import com.acme.finance.spendctl.policybreach.plan.BatchedPolicyBreachOverride;
import com.acme.finance.spendctl.policybreach.plan.SeasonalPolicyBreachBudgetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ApprovalChainWindowFromOverrideBridge {
    private ApprovalChainWindowFromOverrideBridge() {}

    public static Map<String, Double> summarizeBatchedPolicyBreachOverridesForWindow(List<BatchedPolicyBreachOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedPolicyBreachOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ApprovalChainWindow> deriveApprovalChainWindowsFromOverride(List<BatchedPolicyBreachOverride> items) {
        List<ApprovalChainWindow> out = new ArrayList<>();
        for (BatchedPolicyBreachOverride item : items) {
            ApprovalChainWindow derived = ApprovalChainWindows.newApprovalChainWindow(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String applyApprovalChainWindow(ApprovalChainWindow item) {
        return SeasonalPolicyBreachBudgetPolicies.classifySeasonalPolicyBreachBudget(item.adjustedExposure());
    }
}
