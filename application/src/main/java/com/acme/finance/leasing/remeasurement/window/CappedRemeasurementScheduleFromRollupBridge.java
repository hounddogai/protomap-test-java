package com.acme.finance.leasing.remeasurement.window;

import com.acme.finance.leasing.remeasurement.rollup.RemeasurementRollup;
import com.acme.finance.leasing.remeasurement.rollup.RemeasurementSnapshotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedRemeasurementScheduleFromRollupBridge {
    private CappedRemeasurementScheduleFromRollupBridge() {}

    public static Map<String, Double> summarizeRemeasurementRollupsForSchedule(List<RemeasurementRollup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RemeasurementRollup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<CappedRemeasurementSchedule> deriveCappedRemeasurementSchedulesFromRollup(List<RemeasurementRollup> items) {
        List<CappedRemeasurementSchedule> out = new ArrayList<>();
        for (RemeasurementRollup item : items) {
            CappedRemeasurementSchedule derived = CappedRemeasurementSchedules.newCappedRemeasurementSchedule(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String applyCappedRemeasurementSchedule(CappedRemeasurementSchedule item) {
        return RemeasurementSnapshotPolicies.remeasurementSnapshotBucket(item.adjustedExposure());
    }
}
