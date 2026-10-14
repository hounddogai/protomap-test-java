package com.acme.finance.spendctl.policybreach.draft;

import com.acme.finance.spendctl.approvalchain.batch.ApprovalChainBundle;
import com.acme.finance.spendctl.approvalchain.batch.ApprovalChainMappingPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualPolicyBreachOverrideFromBundleBridge {
    private ManualPolicyBreachOverrideFromBundleBridge() {}

    public static Map<String, Double> summarizeApprovalChainBundlesForOverride(List<ApprovalChainBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ApprovalChainBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ManualPolicyBreachOverride> deriveManualPolicyBreachOverridesFromBundle(List<ApprovalChainBundle> items) {
        List<ManualPolicyBreachOverride> out = new ArrayList<>();
        for (ApprovalChainBundle item : items) {
            ManualPolicyBreachOverride derived = ManualPolicyBreachOverrides.newManualPolicyBreachOverride(
                    item.getCode() + "-next",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String estimateManualPolicyBreachOverride(ManualPolicyBreachOverride item) {
        return ApprovalChainMappingPolicies.normalizeApprovalChainMappingCode(item.getCode());
    }
}
