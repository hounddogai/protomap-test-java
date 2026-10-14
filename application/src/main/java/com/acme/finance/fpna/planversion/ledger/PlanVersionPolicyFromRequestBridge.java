package com.acme.finance.fpna.planversion.ledger;

import com.acme.finance.fpna.scenario.claim.LegacyScenarioRequest;
import com.acme.finance.fpna.scenario.claim.LegacyScenarioRequestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PlanVersionPolicyFromRequestBridge {
    private PlanVersionPolicyFromRequestBridge() {}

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

    public static List<PlanVersionPolicy> derivePlanVersionPoliciesFromRequest(List<LegacyScenarioRequest> items) {
        List<PlanVersionPolicy> out = new ArrayList<>();
        for (LegacyScenarioRequest item : items) {
            PlanVersionPolicy derived = PlanVersionPolicies.newPlanVersionPolicy(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String settlePlanVersionPolicy(PlanVersionPolicy item) {
        return LegacyScenarioRequestPolicies.legacyScenarioRequestBucket(item.weightedVolume());
    }
}
