package com.acme.finance.fpna.scenario.scenariotemplate;

import com.acme.finance.fpna.variance.forecast.VarianceForecastPolicies;
import com.acme.finance.fpna.variance.forecast.VarianceItem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingScenarioCycleFromItemBridge {
    private RollingScenarioCycleFromItemBridge() {}

    public static Map<String, Double> summarizeVarianceItemsForCycle(List<VarianceItem> items) {
        Map<String, Double> totals = new HashMap<>();
        for (VarianceItem item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<RollingScenarioCycle> deriveRollingScenarioCyclesFromItem(List<VarianceItem> items) {
        List<RollingScenarioCycle> out = new ArrayList<>();
        for (VarianceItem item : items) {
            RollingScenarioCycle derived = RollingScenarioCycles.newRollingScenarioCycle(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String matchRollingScenarioCycle(RollingScenarioCycle item) {
        return VarianceForecastPolicies.normalizeVarianceForecastCode(item.getCode());
    }
}
