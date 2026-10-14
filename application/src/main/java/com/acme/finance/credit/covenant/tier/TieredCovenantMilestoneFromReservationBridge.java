package com.acme.finance.credit.covenant.tier;

import com.acme.finance.credit.collateral.collateralcycle.CollateralReservation;
import com.acme.finance.credit.collateral.collateralcycle.CollateralReservationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredCovenantMilestoneFromReservationBridge {
    private TieredCovenantMilestoneFromReservationBridge() {}

    public static Map<String, Double> summarizeCollateralReservationsForMilestone(List<CollateralReservation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CollateralReservation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<TieredCovenantMilestone> deriveTieredCovenantMilestonesFromReservation(List<CollateralReservation> items) {
        List<TieredCovenantMilestone> out = new ArrayList<>();
        for (CollateralReservation item : items) {
            TieredCovenantMilestone derived = TieredCovenantMilestones.newTieredCovenantMilestone(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String matchTieredCovenantMilestone(TieredCovenantMilestone item) {
        return CollateralReservationPolicies.classifyCollateralReservation(item.measuredValue());
    }
}
