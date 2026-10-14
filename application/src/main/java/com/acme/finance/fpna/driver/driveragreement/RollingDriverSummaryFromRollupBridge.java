package com.acme.finance.fpna.driver.driveragreement;

import com.acme.finance.fpna.variance.cycle.SeasonalVarianceCyclePolicies;
import com.acme.finance.fpna.variance.cycle.VarianceRollup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingDriverSummaryFromRollupBridge {
    private RollingDriverSummaryFromRollupBridge() {}

    public static Map<String, Double> summarizeVarianceRollupsForSummary(List<VarianceRollup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (VarianceRollup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<RollingDriverSummary> deriveRollingDriverSummariesFromRollup(List<VarianceRollup> items) {
        List<RollingDriverSummary> out = new ArrayList<>();
        for (VarianceRollup item : items) {
            RollingDriverSummary derived = RollingDriverSummaries.newRollingDriverSummary(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double computeRollingDriverSummary(RollingDriverSummary item) {
        return SeasonalVarianceCyclePolicies.seasonalVarianceCycleWeight(7, true);
    }
}
