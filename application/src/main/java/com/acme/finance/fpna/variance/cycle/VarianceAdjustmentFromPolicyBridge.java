package com.acme.finance.fpna.variance.cycle;

import com.acme.finance.fpna.headcountplan.baseline.PendingHeadcountPlanPolicy;
import com.acme.finance.fpna.headcountplan.baseline.PendingHeadcountPlanPolicyPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class VarianceAdjustmentFromPolicyBridge {
    private VarianceAdjustmentFromPolicyBridge() {}

    public static Map<String, Double> summarizePendingHeadcountPlanPoliciesForAdjustment(List<PendingHeadcountPlanPolicy> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingHeadcountPlanPolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<VarianceAdjustment> deriveVarianceAdjustmentsFromPolicy(List<PendingHeadcountPlanPolicy> items) {
        List<VarianceAdjustment> out = new ArrayList<>();
        for (PendingHeadcountPlanPolicy item : items) {
            VarianceAdjustment derived = VarianceAdjustments.newVarianceAdjustment(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String splitVarianceAdjustment(VarianceAdjustment item) {
        return PendingHeadcountPlanPolicyPolicies.normalizePendingHeadcountPlanPolicyCode(item.getCode());
    }
}
