package com.acme.finance.fpna.planversion.adjustment;

import com.acme.finance.fpna.allocation.rollup.ScheduledAllocationException;
import com.acme.finance.fpna.allocation.rollup.ScheduledAllocationExceptionPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PlanVersionAdjustmentFromExceptionBridge {
    private PlanVersionAdjustmentFromExceptionBridge() {}

    public static Map<String, Double> summarizeScheduledAllocationExceptionsForAdjustment(List<ScheduledAllocationException> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduledAllocationException item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<PlanVersionAdjustment> derivePlanVersionAdjustmentsFromException(List<ScheduledAllocationException> items) {
        List<PlanVersionAdjustment> out = new ArrayList<>();
        for (ScheduledAllocationException item : items) {
            PlanVersionAdjustment derived = PlanVersionAdjustments.newPlanVersionAdjustment(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double scorePlanVersionAdjustment(PlanVersionAdjustment item) {
        return ScheduledAllocationExceptionPolicies.scheduledAllocationExceptionWeight(3, true);
    }
}
