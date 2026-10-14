package com.acme.finance.closeops.reconciliation.group;

import com.acme.finance.closeops.reconciliation.reconciliationmilestone.LegacyReconciliationMilestone;
import com.acme.finance.closeops.reconciliation.reconciliationmilestone.ReconciliationSegmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackReconciliationGroupFromMilestoneBridge {
    private FallbackReconciliationGroupFromMilestoneBridge() {}

    public static Map<String, Double> summarizeLegacyReconciliationMilestonesForGroup(List<LegacyReconciliationMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyReconciliationMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackReconciliationGroup> deriveFallbackReconciliationGroupsFromMilestone(List<LegacyReconciliationMilestone> items) {
        List<FallbackReconciliationGroup> out = new ArrayList<>();
        for (LegacyReconciliationMilestone item : items) {
            FallbackReconciliationGroup derived = FallbackReconciliationGroups.newFallbackReconciliationGroup(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double assignFallbackReconciliationGroup(FallbackReconciliationGroup item) {
        return ReconciliationSegmentPolicies.reconciliationSegmentWeight(1, true);
    }
}
