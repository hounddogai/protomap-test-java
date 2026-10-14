package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import com.acme.finance.closeops.accrual.milestone.AdaptiveAccrualMilestone;
import com.acme.finance.closeops.accrual.milestone.AdaptiveAccrualMilestonePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledReconciliationGroupFromMilestoneBridge {
    private ScheduledReconciliationGroupFromMilestoneBridge() {}

    public static Map<String, Double> summarizeAdaptiveAccrualMilestonesForGroup(List<AdaptiveAccrualMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AdaptiveAccrualMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledReconciliationGroup> deriveScheduledReconciliationGroupsFromMilestone(List<AdaptiveAccrualMilestone> items) {
        List<ScheduledReconciliationGroup> out = new ArrayList<>();
        for (AdaptiveAccrualMilestone item : items) {
            ScheduledReconciliationGroup derived = ScheduledReconciliationGroups.newScheduledReconciliationGroup(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String deriveScheduledReconciliationGroup(ScheduledReconciliationGroup item) {
        return AdaptiveAccrualMilestonePolicies.adaptiveAccrualMilestoneBucket(item.weightedTotal());
    }
}
