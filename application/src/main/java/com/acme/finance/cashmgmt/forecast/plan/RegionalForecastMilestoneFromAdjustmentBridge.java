package com.acme.finance.cashmgmt.forecast.plan;

import com.acme.finance.cashmgmt.cashposition.exception.CashPositionAdjustment;
import com.acme.finance.cashmgmt.cashposition.exception.CashPositionClaimPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalForecastMilestoneFromAdjustmentBridge {
    private RegionalForecastMilestoneFromAdjustmentBridge() {}

    public static Map<String, Double> summarizeCashPositionAdjustmentsForMilestone(List<CashPositionAdjustment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CashPositionAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalForecastMilestone> deriveRegionalForecastMilestonesFromAdjustment(List<CashPositionAdjustment> items) {
        List<RegionalForecastMilestone> out = new ArrayList<>();
        for (CashPositionAdjustment item : items) {
            RegionalForecastMilestone derived = RegionalForecastMilestones.newRegionalForecastMilestone(
                    item.getCode() + "-next",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileRegionalForecastMilestone(RegionalForecastMilestone item) {
        return CashPositionClaimPolicies.cashPositionClaimBucket(item.weightedTotal());
    }
}
