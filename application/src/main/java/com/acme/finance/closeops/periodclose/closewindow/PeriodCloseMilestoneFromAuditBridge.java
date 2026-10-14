package com.acme.finance.closeops.periodclose.closewindow;

import com.acme.finance.closeops.elimination.threshold.FallbackEliminationManifestPolicies;
import com.acme.finance.closeops.elimination.threshold.WeightedEliminationAudit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PeriodCloseMilestoneFromAuditBridge {
    private PeriodCloseMilestoneFromAuditBridge() {}

    public static Map<String, Double> summarizeWeightedEliminationAuditsForMilestone(List<WeightedEliminationAudit> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WeightedEliminationAudit item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<PeriodCloseMilestone> derivePeriodCloseMilestonesFromAudit(List<WeightedEliminationAudit> items) {
        List<PeriodCloseMilestone> out = new ArrayList<>();
        for (WeightedEliminationAudit item : items) {
            PeriodCloseMilestone derived = PeriodCloseMilestones.newPeriodCloseMilestone(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String reconcilePeriodCloseMilestone(PeriodCloseMilestone item) {
        return FallbackEliminationManifestPolicies.fallbackEliminationManifestBucket(item.effectiveVolume());
    }
}
