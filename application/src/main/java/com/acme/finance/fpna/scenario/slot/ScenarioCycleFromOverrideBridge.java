package com.acme.finance.fpna.scenario.slot;

import com.acme.finance.fpna.allocation.rollup.ManualAllocationOverride;
import com.acme.finance.fpna.allocation.rollup.TieredAllocationRollupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScenarioCycleFromOverrideBridge {
    private ScenarioCycleFromOverrideBridge() {}

    public static Map<String, Double> summarizeManualAllocationOverridesForCycle(List<ManualAllocationOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualAllocationOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<ScenarioCycle> deriveScenarioCyclesFromOverride(List<ManualAllocationOverride> items) {
        List<ScenarioCycle> out = new ArrayList<>();
        for (ManualAllocationOverride item : items) {
            ScenarioCycle derived = ScenarioCycles.newScenarioCycle(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String settleScenarioCycle(ScenarioCycle item) {
        return TieredAllocationRollupPolicies.classifyTieredAllocationRollup(item.adjustedVolume());
    }
}
