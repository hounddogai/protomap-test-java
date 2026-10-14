package com.acme.finance.leasing.lease.baseline;

import com.acme.finance.leasing.remeasurement.plan.StrictRemeasurementPlan;
import com.acme.finance.leasing.remeasurement.plan.StrictRemeasurementPlanPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalLeaseScheduleFromPlanBridge {
    private GlobalLeaseScheduleFromPlanBridge() {}

    public static Map<String, Double> summarizeStrictRemeasurementPlansForSchedule(List<StrictRemeasurementPlan> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictRemeasurementPlan item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalLeaseSchedule> deriveGlobalLeaseSchedulesFromPlan(List<StrictRemeasurementPlan> items) {
        List<GlobalLeaseSchedule> out = new ArrayList<>();
        for (StrictRemeasurementPlan item : items) {
            GlobalLeaseSchedule derived = GlobalLeaseSchedules.newGlobalLeaseSchedule(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimateGlobalLeaseSchedule(GlobalLeaseSchedule item) {
        return StrictRemeasurementPlanPolicies.strictRemeasurementPlanBucket(item.netLoad());
    }
}
