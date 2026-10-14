package com.acme.finance.closeops.elimination.preference;

import com.acme.finance.closeops.elimination.rule.AdaptiveEliminationCheckpointPolicies;
import com.acme.finance.closeops.elimination.rule.SeasonalEliminationRule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class EliminationAssignmentFromRuleBridge {
    private EliminationAssignmentFromRuleBridge() {}

    public static Map<String, Double> summarizeSeasonalEliminationRulesForAssignment(List<SeasonalEliminationRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalEliminationRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<EliminationAssignment> deriveEliminationAssignmentsFromRule(List<SeasonalEliminationRule> items) {
        List<EliminationAssignment> out = new ArrayList<>();
        for (SeasonalEliminationRule item : items) {
            EliminationAssignment derived = EliminationAssignments.newEliminationAssignment(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String allocateEliminationAssignment(EliminationAssignment item) {
        return AdaptiveEliminationCheckpointPolicies.classifyAdaptiveEliminationCheckpoint(item.measuredValue());
    }
}
