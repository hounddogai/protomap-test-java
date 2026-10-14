package com.acme.finance.regreport.statutoryreturn.score;

import com.acme.finance.regreport.validation.request.RollingValidationMapping;
import com.acme.finance.regreport.validation.request.RollingValidationMappingPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyStatutoryReturnScoreFromMappingBridge {
    private LegacyStatutoryReturnScoreFromMappingBridge() {}

    public static Map<String, Double> summarizeRollingValidationMappingsForScore(List<RollingValidationMapping> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingValidationMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyStatutoryReturnScore> deriveLegacyStatutoryReturnScoresFromMapping(List<RollingValidationMapping> items) {
        List<LegacyStatutoryReturnScore> out = new ArrayList<>();
        for (RollingValidationMapping item : items) {
            LegacyStatutoryReturnScore derived = LegacyStatutoryReturnScores.newLegacyStatutoryReturnScore(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double applyLegacyStatutoryReturnScore(LegacyStatutoryReturnScore item) {
        return RollingValidationMappingPolicies.rollingValidationMappingWeight(7, true);
    }
}
