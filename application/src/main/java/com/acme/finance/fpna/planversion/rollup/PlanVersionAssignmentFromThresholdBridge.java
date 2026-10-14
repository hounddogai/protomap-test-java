package com.acme.finance.fpna.planversion.rollup;

import com.acme.finance.fpna.variance.threshold.PrimaryVarianceThresholdPolicies;
import com.acme.finance.fpna.variance.threshold.VarianceThreshold;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PlanVersionAssignmentFromThresholdBridge {
    private PlanVersionAssignmentFromThresholdBridge() {}

    public static Map<String, Double> summarizeVarianceThresholdsForAssignment(List<VarianceThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (VarianceThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<PlanVersionAssignment> derivePlanVersionAssignmentsFromThreshold(List<VarianceThreshold> items) {
        List<PlanVersionAssignment> out = new ArrayList<>();
        for (VarianceThreshold item : items) {
            PlanVersionAssignment derived = PlanVersionAssignments.newPlanVersionAssignment(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimatePlanVersionAssignment(PlanVersionAssignment item) {
        return PrimaryVarianceThresholdPolicies.normalizePrimaryVarianceThresholdCode(item.getCode());
    }
}
