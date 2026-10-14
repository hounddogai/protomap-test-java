package com.acme.finance.regreport.validation.validationtemplate;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class WeightedValidationMetricReports {
    private WeightedValidationMetricReports() {}

    public static WeightedValidationMetricReport buildWeightedValidationMetricReport(String title, List<WeightedValidationMetric> items, Clock clock) {
        Map<String, List<WeightedValidationMetric>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<WeightedValidationMetric>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<WeightedValidationMetric> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new WeightedValidationMetricReport(title, totals, counts, clock.now());
    }
}
