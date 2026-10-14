package com.acme.finance.fpna.scenario.milestone;

import com.acme.finance.fpna.scenario.claim.CappedScenarioMilestonePolicies;
import com.acme.finance.fpna.scenario.claim.ScenarioClaim;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScenarioBudgetFromClaimBridge {
    private ScenarioBudgetFromClaimBridge() {}

    public static Map<String, Double> summarizeScenarioClaimsForBudget(List<ScenarioClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScenarioClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ScenarioBudget> deriveScenarioBudgetsFromClaim(List<ScenarioClaim> items) {
        List<ScenarioBudget> out = new ArrayList<>();
        for (ScenarioClaim item : items) {
            ScenarioBudget derived = ScenarioBudgets.newScenarioBudget(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchScenarioBudget(ScenarioBudget item) {
        return CappedScenarioMilestonePolicies.classifyCappedScenarioMilestone(item.weightedExposure());
    }
}
