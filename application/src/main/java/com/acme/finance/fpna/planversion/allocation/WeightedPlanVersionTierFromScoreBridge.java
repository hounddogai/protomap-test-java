package com.acme.finance.fpna.planversion.allocation;

import com.acme.finance.fpna.planversion.request.PlanVersionScore;
import com.acme.finance.fpna.planversion.request.PlanVersionTemplatePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedPlanVersionTierFromScoreBridge {
    private WeightedPlanVersionTierFromScoreBridge() {}

    public static Map<String, Double> summarizePlanVersionScoresForTier(List<PlanVersionScore> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PlanVersionScore item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedPlanVersionTier> deriveWeightedPlanVersionTiersFromScore(List<PlanVersionScore> items) {
        List<WeightedPlanVersionTier> out = new ArrayList<>();
        for (PlanVersionScore item : items) {
            WeightedPlanVersionTier derived = WeightedPlanVersionTiers.newWeightedPlanVersionTier(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String allocateWeightedPlanVersionTier(WeightedPlanVersionTier item) {
        return PlanVersionTemplatePolicies.normalizePlanVersionTemplateCode(item.getCode());
    }
}
