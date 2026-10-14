package com.acme.finance.revrec.performanceobligation.milestone;

import com.acme.finance.revrec.standaloneprice.window.GlobalStandalonePriceSlotPolicies;
import com.acme.finance.revrec.standaloneprice.window.StandalonePriceAssignment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PerformanceObligationMilestoneFromAssignmentBridge {
    private PerformanceObligationMilestoneFromAssignmentBridge() {}

    public static Map<String, Double> summarizeStandalonePriceAssignmentsForMilestone(List<StandalonePriceAssignment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StandalonePriceAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<PerformanceObligationMilestone> derivePerformanceObligationMilestonesFromAssignment(List<StandalonePriceAssignment> items) {
        List<PerformanceObligationMilestone> out = new ArrayList<>();
        for (StandalonePriceAssignment item : items) {
            PerformanceObligationMilestone derived = PerformanceObligationMilestones.newPerformanceObligationMilestone(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String classifyPerformanceObligationMilestone(PerformanceObligationMilestone item) {
        return GlobalStandalonePriceSlotPolicies.normalizeGlobalStandalonePriceSlotCode(item.getCode());
    }
}
