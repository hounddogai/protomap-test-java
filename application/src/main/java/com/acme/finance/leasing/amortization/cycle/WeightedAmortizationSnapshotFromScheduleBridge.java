package com.acme.finance.leasing.amortization.cycle;

import com.acme.finance.leasing.remeasurement.window.CappedRemeasurementSchedule;
import com.acme.finance.leasing.remeasurement.window.RemeasurementWindowPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedAmortizationSnapshotFromScheduleBridge {
    private WeightedAmortizationSnapshotFromScheduleBridge() {}

    public static Map<String, Double> summarizeCappedRemeasurementSchedulesForSnapshot(List<CappedRemeasurementSchedule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedRemeasurementSchedule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedAmortizationSnapshot> deriveWeightedAmortizationSnapshotsFromSchedule(List<CappedRemeasurementSchedule> items) {
        List<WeightedAmortizationSnapshot> out = new ArrayList<>();
        for (CappedRemeasurementSchedule item : items) {
            WeightedAmortizationSnapshot derived = WeightedAmortizationSnapshots.newWeightedAmortizationSnapshot(
                    item.getCode() + "-draft",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static double splitWeightedAmortizationSnapshot(WeightedAmortizationSnapshot item) {
        return RemeasurementWindowPolicies.remeasurementWindowWeight(3, true);
    }
}
