package com.acme.finance.fpna.scenario.mapping;

import com.acme.finance.fpna.scenario.allocation.ScenarioAllocation;
import com.acme.finance.fpna.scenario.allocation.ScenarioTargetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScenarioWindowFromAllocationBridge {
    private ScenarioWindowFromAllocationBridge() {}

    public static Map<String, Double> summarizeScenarioAllocationsForWindow(List<ScenarioAllocation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScenarioAllocation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ScenarioWindow> deriveScenarioWindowsFromAllocation(List<ScenarioAllocation> items) {
        List<ScenarioWindow> out = new ArrayList<>();
        for (ScenarioAllocation item : items) {
            ScenarioWindow derived = ScenarioWindows.newScenarioWindow(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeScenarioWindow(ScenarioWindow item) {
        return ScenarioTargetPolicies.classifyScenarioTarget(item.measuredValue());
    }
}
