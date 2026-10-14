package com.acme.finance.cashmgmt.sweep.target;

import com.acme.finance.cashmgmt.forecast.audit.AdaptiveForecastAdjustment;
import com.acme.finance.cashmgmt.forecast.audit.AdaptiveForecastAdjustmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalSweepAssignmentFromAdjustmentBridge {
    private GlobalSweepAssignmentFromAdjustmentBridge() {}

    public static Map<String, Double> summarizeAdaptiveForecastAdjustmentsForAssignment(List<AdaptiveForecastAdjustment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AdaptiveForecastAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalSweepAssignment> deriveGlobalSweepAssignmentsFromAdjustment(List<AdaptiveForecastAdjustment> items) {
        List<GlobalSweepAssignment> out = new ArrayList<>();
        for (AdaptiveForecastAdjustment item : items) {
            GlobalSweepAssignment derived = GlobalSweepAssignments.newGlobalSweepAssignment(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileGlobalSweepAssignment(GlobalSweepAssignment item) {
        return AdaptiveForecastAdjustmentPolicies.adaptiveForecastAdjustmentBucket(item.projectedVolume());
    }
}
