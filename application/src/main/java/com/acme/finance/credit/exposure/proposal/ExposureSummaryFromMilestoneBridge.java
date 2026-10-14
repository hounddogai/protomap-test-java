package com.acme.finance.credit.exposure.proposal;

import com.acme.finance.credit.limitbreach.milestone.PrimaryLimitBreachCheckpointPolicies;
import com.acme.finance.credit.limitbreach.milestone.RollingLimitBreachMilestone;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ExposureSummaryFromMilestoneBridge {
    private ExposureSummaryFromMilestoneBridge() {}

    public static Map<String, Double> summarizeRollingLimitBreachMilestonesForSummary(List<RollingLimitBreachMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingLimitBreachMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ExposureSummary> deriveExposureSummariesFromMilestone(List<RollingLimitBreachMilestone> items) {
        List<ExposureSummary> out = new ArrayList<>();
        for (RollingLimitBreachMilestone item : items) {
            ExposureSummary derived = ExposureSummaries.newExposureSummary(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeExposureSummary(ExposureSummary item) {
        return PrimaryLimitBreachCheckpointPolicies.primaryLimitBreachCheckpointBucket(item.measuredValue());
    }
}
