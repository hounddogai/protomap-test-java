package com.acme.finance.fpna.allocation.profile;

import com.acme.finance.fpna.scenario.mapping.ScenarioMapping;
import com.acme.finance.fpna.scenario.mapping.ScenarioMappingPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AllocationRollupFromMappingBridge {
    private AllocationRollupFromMappingBridge() {}

    public static Map<String, Double> summarizeScenarioMappingsForRollup(List<ScenarioMapping> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScenarioMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<AllocationRollup> deriveAllocationRollupsFromMapping(List<ScenarioMapping> items) {
        List<AllocationRollup> out = new ArrayList<>();
        for (ScenarioMapping item : items) {
            AllocationRollup derived = AllocationRollups.newAllocationRollup(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeAllocationRollup(AllocationRollup item) {
        return ScenarioMappingPolicies.normalizeScenarioMappingCode(item.getCode());
    }
}
