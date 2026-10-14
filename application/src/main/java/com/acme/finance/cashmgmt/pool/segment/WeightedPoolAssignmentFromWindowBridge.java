package com.acme.finance.cashmgmt.pool.segment;

import com.acme.finance.cashmgmt.cashposition.checkpoint.CashPositionWindow;
import com.acme.finance.cashmgmt.cashposition.checkpoint.ScheduledCashPositionCheckpointPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedPoolAssignmentFromWindowBridge {
    private WeightedPoolAssignmentFromWindowBridge() {}

    public static Map<String, Double> summarizeCashPositionWindowsForAssignment(List<CashPositionWindow> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CashPositionWindow item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedPoolAssignment> deriveWeightedPoolAssignmentsFromWindow(List<CashPositionWindow> items) {
        List<WeightedPoolAssignment> out = new ArrayList<>();
        for (CashPositionWindow item : items) {
            WeightedPoolAssignment derived = WeightedPoolAssignments.newWeightedPoolAssignment(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String splitWeightedPoolAssignment(WeightedPoolAssignment item) {
        return ScheduledCashPositionCheckpointPolicies.scheduledCashPositionCheckpointBucket(item.netVolume());
    }
}
