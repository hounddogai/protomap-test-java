package com.acme.finance.spendctl.approvalchain.overrideitem;

import com.acme.finance.spendctl.vendorspend.budget.VendorSpendBudget;
import com.acme.finance.spendctl.vendorspend.budget.VendorSpendBudgetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ApprovalChainPreferenceFromBudgetBridge {
    private ApprovalChainPreferenceFromBudgetBridge() {}

    public static Map<String, Double> summarizeVendorSpendBudgetsForPreference(List<VendorSpendBudget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (VendorSpendBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ApprovalChainPreference> deriveApprovalChainPreferencesFromBudget(List<VendorSpendBudget> items) {
        List<ApprovalChainPreference> out = new ArrayList<>();
        for (VendorSpendBudget item : items) {
            ApprovalChainPreference derived = ApprovalChainPreferences.newApprovalChainPreference(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String projectApprovalChainPreference(ApprovalChainPreference item) {
        return VendorSpendBudgetPolicies.vendorSpendBudgetBucket(item.adjustedVolume());
    }
}
