package com.acme.finance.fpna.scenario.estimate;

import com.acme.finance.fpna.variance.variancegroup.PrimaryVarianceGroupPolicies;
import com.acme.finance.fpna.variance.variancegroup.VarianceClaim;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScenarioEstimateFromClaimBridge {
    private ScenarioEstimateFromClaimBridge() {}

    public static Map<String, Double> summarizeVarianceClaimsForEstimate(List<VarianceClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (VarianceClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<ScenarioEstimate> deriveScenarioEstimatesFromClaim(List<VarianceClaim> items) {
        List<ScenarioEstimate> out = new ArrayList<>();
        for (VarianceClaim item : items) {
            ScenarioEstimate derived = ScenarioEstimates.newScenarioEstimate(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String allocateScenarioEstimate(ScenarioEstimate item) {
        return PrimaryVarianceGroupPolicies.classifyPrimaryVarianceGroup(item.adjustedValue());
    }
}
