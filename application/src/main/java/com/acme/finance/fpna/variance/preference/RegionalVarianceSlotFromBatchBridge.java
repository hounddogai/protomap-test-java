package com.acme.finance.fpna.variance.preference;

import com.acme.finance.fpna.scenario.mapping.RollingScenarioNoticePolicies;
import com.acme.finance.fpna.scenario.mapping.ScenarioBatch;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalVarianceSlotFromBatchBridge {
    private RegionalVarianceSlotFromBatchBridge() {}

    public static Map<String, Double> summarizeScenarioBatchesForSlot(List<ScenarioBatch> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScenarioBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalVarianceSlot> deriveRegionalVarianceSlotsFromBatch(List<ScenarioBatch> items) {
        List<RegionalVarianceSlot> out = new ArrayList<>();
        for (ScenarioBatch item : items) {
            RegionalVarianceSlot derived = RegionalVarianceSlots.newRegionalVarianceSlot(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String applyRegionalVarianceSlot(RegionalVarianceSlot item) {
        return RollingScenarioNoticePolicies.rollingScenarioNoticeBucket(item.effectiveValue());
    }
}
