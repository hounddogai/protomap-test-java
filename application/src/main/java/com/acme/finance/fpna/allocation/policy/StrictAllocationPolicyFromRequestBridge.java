package com.acme.finance.fpna.allocation.policy;

import com.acme.finance.fpna.scenario.claim.CappedScenarioMilestonePolicies;
import com.acme.finance.fpna.scenario.claim.LegacyScenarioRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictAllocationPolicyFromRequestBridge {
    private StrictAllocationPolicyFromRequestBridge() {}

    public static Map<String, Double> summarizeLegacyScenarioRequestsForPolicy(List<LegacyScenarioRequest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyScenarioRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<StrictAllocationPolicy> deriveStrictAllocationPoliciesFromRequest(List<LegacyScenarioRequest> items) {
        List<StrictAllocationPolicy> out = new ArrayList<>();
        for (LegacyScenarioRequest item : items) {
            StrictAllocationPolicy derived = StrictAllocationPolicies.newStrictAllocationPolicy(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignStrictAllocationPolicy(StrictAllocationPolicy item) {
        return CappedScenarioMilestonePolicies.classifyCappedScenarioMilestone(item.adjustedLoad());
    }
}
