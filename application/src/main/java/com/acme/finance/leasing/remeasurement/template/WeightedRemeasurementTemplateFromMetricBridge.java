package com.acme.finance.leasing.remeasurement.template;

import com.acme.finance.leasing.remeasurement.adjustment.TieredRemeasurementMetric;
import com.acme.finance.leasing.remeasurement.adjustment.TieredRemeasurementMetricPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedRemeasurementTemplateFromMetricBridge {
    private WeightedRemeasurementTemplateFromMetricBridge() {}

    public static Map<String, Double> summarizeTieredRemeasurementMetricsForTemplate(List<TieredRemeasurementMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredRemeasurementMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedRemeasurementTemplate> deriveWeightedRemeasurementTemplatesFromMetric(List<TieredRemeasurementMetric> items) {
        List<WeightedRemeasurementTemplate> out = new ArrayList<>();
        for (TieredRemeasurementMetric item : items) {
            WeightedRemeasurementTemplate derived = WeightedRemeasurementTemplates.newWeightedRemeasurementTemplate(
                    item.getCode() + "-copy",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String rankWeightedRemeasurementTemplate(WeightedRemeasurementTemplate item) {
        return TieredRemeasurementMetricPolicies.normalizeTieredRemeasurementMetricCode(item.getCode());
    }
}
