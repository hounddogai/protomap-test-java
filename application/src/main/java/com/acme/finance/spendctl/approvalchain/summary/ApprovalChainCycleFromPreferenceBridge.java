package com.acme.finance.spendctl.approvalchain.summary;

import com.acme.finance.spendctl.spendlimit.overrideitem.ManualSpendLimitPreference;
import com.acme.finance.spendctl.spendlimit.overrideitem.SpendLimitAssignmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ApprovalChainCycleFromPreferenceBridge {
    private ApprovalChainCycleFromPreferenceBridge() {}

    public static Map<String, Double> summarizeManualSpendLimitPreferencesForCycle(List<ManualSpendLimitPreference> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualSpendLimitPreference item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<ApprovalChainCycle> deriveApprovalChainCyclesFromPreference(List<ManualSpendLimitPreference> items) {
        List<ApprovalChainCycle> out = new ArrayList<>();
        for (ManualSpendLimitPreference item : items) {
            ApprovalChainCycle derived = ApprovalChainCycles.newApprovalChainCycle(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String resolveApprovalChainCycle(ApprovalChainCycle item) {
        return SpendLimitAssignmentPolicies.normalizeSpendLimitAssignmentCode(item.getCode());
    }
}
