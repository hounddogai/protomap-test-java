package com.acme.finance.fpna.variance.bundle;

import com.acme.finance.fpna.planversion.rollup.PlanVersionAssignment;
import com.acme.finance.fpna.planversion.rollup.PlanVersionRollupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class VarianceBundleFromAssignmentBridge {
    private VarianceBundleFromAssignmentBridge() {}

    public static Map<String, Double> summarizePlanVersionAssignmentsForBundle(List<PlanVersionAssignment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PlanVersionAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<VarianceBundle> deriveVarianceBundlesFromAssignment(List<PlanVersionAssignment> items) {
        List<VarianceBundle> out = new ArrayList<>();
        for (PlanVersionAssignment item : items) {
            VarianceBundle derived = VarianceBundles.newVarianceBundle(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String settleVarianceBundle(VarianceBundle item) {
        return PlanVersionRollupPolicies.normalizePlanVersionRollupCode(item.getCode());
    }
}
