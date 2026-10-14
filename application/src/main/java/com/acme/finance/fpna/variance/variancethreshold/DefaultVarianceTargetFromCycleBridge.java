package com.acme.finance.fpna.variance.variancethreshold;

import com.acme.finance.fpna.scenario.scenariotemplate.RollingScenarioCycle;
import com.acme.finance.fpna.scenario.scenariotemplate.RollingScenarioCyclePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultVarianceTargetFromCycleBridge {
    private DefaultVarianceTargetFromCycleBridge() {}

    public static Map<String, Double> summarizeRollingScenarioCyclesForTarget(List<RollingScenarioCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingScenarioCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultVarianceTarget> deriveDefaultVarianceTargetsFromCycle(List<RollingScenarioCycle> items) {
        List<DefaultVarianceTarget> out = new ArrayList<>();
        for (RollingScenarioCycle item : items) {
            DefaultVarianceTarget derived = DefaultVarianceTargets.newDefaultVarianceTarget(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String computeDefaultVarianceTarget(DefaultVarianceTarget item) {
        return RollingScenarioCyclePolicies.rollingScenarioCycleBucket(item.weightedValue());
    }
}
