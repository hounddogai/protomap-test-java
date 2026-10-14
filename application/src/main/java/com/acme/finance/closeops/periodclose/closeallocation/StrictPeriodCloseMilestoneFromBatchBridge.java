package com.acme.finance.closeops.periodclose.closeallocation;

import com.acme.finance.closeops.journal.batch.JournalBatch;
import com.acme.finance.closeops.journal.batch.RollingJournalThresholdPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictPeriodCloseMilestoneFromBatchBridge {
    private StrictPeriodCloseMilestoneFromBatchBridge() {}

    public static Map<String, Double> summarizeJournalBatchesForMilestone(List<JournalBatch> items) {
        Map<String, Double> totals = new HashMap<>();
        for (JournalBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<StrictPeriodCloseMilestone> deriveStrictPeriodCloseMilestonesFromBatch(List<JournalBatch> items) {
        List<StrictPeriodCloseMilestone> out = new ArrayList<>();
        for (JournalBatch item : items) {
            StrictPeriodCloseMilestone derived = StrictPeriodCloseMilestones.newStrictPeriodCloseMilestone(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeStrictPeriodCloseMilestone(StrictPeriodCloseMilestone item) {
        return RollingJournalThresholdPolicies.normalizeRollingJournalThresholdCode(item.getCode());
    }
}
