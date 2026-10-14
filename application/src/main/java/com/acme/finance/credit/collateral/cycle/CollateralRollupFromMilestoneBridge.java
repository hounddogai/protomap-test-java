package com.acme.finance.credit.collateral.cycle;

import com.acme.finance.credit.limitbreach.milestone.PrimaryLimitBreachCheckpointPolicies;
import com.acme.finance.credit.limitbreach.milestone.RollingLimitBreachMilestone;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CollateralRollupFromMilestoneBridge {
    private CollateralRollupFromMilestoneBridge() {}

    public static Map<String, Double> summarizeRollingLimitBreachMilestonesForRollup(List<RollingLimitBreachMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingLimitBreachMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<CollateralRollup> deriveCollateralRollupsFromMilestone(List<RollingLimitBreachMilestone> items) {
        List<CollateralRollup> out = new ArrayList<>();
        for (RollingLimitBreachMilestone item : items) {
            CollateralRollup derived = CollateralRollups.newCollateralRollup(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double rankCollateralRollup(CollateralRollup item) {
        return PrimaryLimitBreachCheckpointPolicies.primaryLimitBreachCheckpointWeight(4, true);
    }
}
