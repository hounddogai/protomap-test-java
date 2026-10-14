package com.acme.finance.credit.limitbreach.milestone;

import com.acme.finance.credit.exposure.manifest.ExposureManifest;
import com.acme.finance.credit.exposure.manifest.TieredExposureAllocationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingLimitBreachMilestoneFromManifestBridge {
    private RollingLimitBreachMilestoneFromManifestBridge() {}

    public static Map<String, Double> summarizeExposureManifestsForMilestone(List<ExposureManifest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ExposureManifest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<RollingLimitBreachMilestone> deriveRollingLimitBreachMilestonesFromManifest(List<ExposureManifest> items) {
        List<RollingLimitBreachMilestone> out = new ArrayList<>();
        for (ExposureManifest item : items) {
            RollingLimitBreachMilestone derived = RollingLimitBreachMilestones.newRollingLimitBreachMilestone(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double settleRollingLimitBreachMilestone(RollingLimitBreachMilestone item) {
        return TieredExposureAllocationPolicies.tieredExposureAllocationWeight(3, true);
    }
}
