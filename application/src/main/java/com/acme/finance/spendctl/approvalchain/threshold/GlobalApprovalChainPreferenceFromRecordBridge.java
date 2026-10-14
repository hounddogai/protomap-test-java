package com.acme.finance.spendctl.approvalchain.threshold;

import com.acme.finance.spendctl.policybreach.baseline.FallbackPolicyBreachRecord;
import com.acme.finance.spendctl.policybreach.baseline.FallbackPolicyBreachRecordPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalApprovalChainPreferenceFromRecordBridge {
    private GlobalApprovalChainPreferenceFromRecordBridge() {}

    public static Map<String, Double> summarizeFallbackPolicyBreachRecordsForPreference(List<FallbackPolicyBreachRecord> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackPolicyBreachRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalApprovalChainPreference> deriveGlobalApprovalChainPreferencesFromRecord(List<FallbackPolicyBreachRecord> items) {
        List<GlobalApprovalChainPreference> out = new ArrayList<>();
        for (FallbackPolicyBreachRecord item : items) {
            GlobalApprovalChainPreference derived = GlobalApprovalChainPreferences.newGlobalApprovalChainPreference(
                    item.getCode() + "-next",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static double rankGlobalApprovalChainPreference(GlobalApprovalChainPreference item) {
        return FallbackPolicyBreachRecordPolicies.fallbackPolicyBreachRecordWeight(1, true);
    }
}
