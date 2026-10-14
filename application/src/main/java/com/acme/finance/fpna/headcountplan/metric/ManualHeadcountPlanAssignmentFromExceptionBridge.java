package com.acme.finance.fpna.headcountplan.metric;

import com.acme.finance.fpna.allocation.rollup.ScheduledAllocationException;
import com.acme.finance.fpna.allocation.rollup.ScheduledAllocationExceptionPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualHeadcountPlanAssignmentFromExceptionBridge {
    private ManualHeadcountPlanAssignmentFromExceptionBridge() {}

    public static Map<String, Double> summarizeScheduledAllocationExceptionsForAssignment(List<ScheduledAllocationException> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduledAllocationException item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<ManualHeadcountPlanAssignment> deriveManualHeadcountPlanAssignmentsFromException(List<ScheduledAllocationException> items) {
        List<ManualHeadcountPlanAssignment> out = new ArrayList<>();
        for (ScheduledAllocationException item : items) {
            ManualHeadcountPlanAssignment derived = ManualHeadcountPlanAssignments.newManualHeadcountPlanAssignment(
                    item.getCode() + "-draft",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static double planManualHeadcountPlanAssignment(ManualHeadcountPlanAssignment item) {
        return ScheduledAllocationExceptionPolicies.scheduledAllocationExceptionWeight(5, true);
    }
}
