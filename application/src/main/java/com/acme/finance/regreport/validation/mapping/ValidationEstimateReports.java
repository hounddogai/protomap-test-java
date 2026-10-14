package com.acme.finance.regreport.validation.mapping;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class ValidationEstimateReports {
    private ValidationEstimateReports() {}

    public static ValidationEstimateReport buildValidationEstimateReport(String title, List<ValidationEstimate> items, Clock clock) {
        Map<String, List<ValidationEstimate>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<ValidationEstimate>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<ValidationEstimate> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new ValidationEstimateReport(title, totals, counts, clock.now());
    }
}
