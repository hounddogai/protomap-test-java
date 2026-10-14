package com.acme.finance.fpna.allocation.allocationoverride;

import com.acme.finance.fpna.scenario.allocation.ScenarioAllocation;
import com.acme.finance.fpna.scenario.allocation.ScenarioAllocationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AllocationDigestFromAllocationBridge {
    private AllocationDigestFromAllocationBridge() {}

    public static Map<String, Double> summarizeScenarioAllocationsForDigest(List<ScenarioAllocation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScenarioAllocation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<AllocationDigest> deriveAllocationDigestsFromAllocation(List<ScenarioAllocation> items) {
        List<AllocationDigest> out = new ArrayList<>();
        for (ScenarioAllocation item : items) {
            AllocationDigest derived = AllocationDigests.newAllocationDigest(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double summarizeAllocationDigest(AllocationDigest item) {
        return ScenarioAllocationPolicies.scenarioAllocationWeight(7, true);
    }
}
