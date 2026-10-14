package com.acme.finance.fpna.scenario.claim;

import com.acme.finance.fpna.headcountplan.batch.AdaptiveHeadcountPlanBatchPolicies;
import com.acme.finance.fpna.headcountplan.batch.HeadcountPlanEstimate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScenarioClaimFromEstimateBridge {
    private ScenarioClaimFromEstimateBridge() {}

    public static Map<String, Double> summarizeHeadcountPlanEstimatesForClaim(List<HeadcountPlanEstimate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (HeadcountPlanEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ScenarioClaim> deriveScenarioClaimsFromEstimate(List<HeadcountPlanEstimate> items) {
        List<ScenarioClaim> out = new ArrayList<>();
        for (HeadcountPlanEstimate item : items) {
            ScenarioClaim derived = ScenarioClaims.newScenarioClaim(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String balanceScenarioClaim(ScenarioClaim item) {
        return AdaptiveHeadcountPlanBatchPolicies.normalizeAdaptiveHeadcountPlanBatchCode(item.getCode());
    }
}
