package com.acme.finance.leasing.remeasurement.adjustment;

import com.acme.finance.leasing.lease.bundle.LeaseBatchPolicies;
import com.acme.finance.leasing.lease.bundle.SeasonalLeaseSchedule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredRemeasurementMetricFromScheduleBridge {
    private TieredRemeasurementMetricFromScheduleBridge() {}

    public static Map<String, Double> summarizeSeasonalLeaseSchedulesForMetric(List<SeasonalLeaseSchedule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalLeaseSchedule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<TieredRemeasurementMetric> deriveTieredRemeasurementMetricsFromSchedule(List<SeasonalLeaseSchedule> items) {
        List<TieredRemeasurementMetric> out = new ArrayList<>();
        for (SeasonalLeaseSchedule item : items) {
            TieredRemeasurementMetric derived = TieredRemeasurementMetrics.newTieredRemeasurementMetric(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String settleTieredRemeasurementMetric(TieredRemeasurementMetric item) {
        return LeaseBatchPolicies.classifyLeaseBatch(item.netExposure());
    }
}
