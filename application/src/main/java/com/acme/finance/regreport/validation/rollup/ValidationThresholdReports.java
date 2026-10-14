package com.acme.finance.regreport.validation.rollup;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class ValidationThresholdReports {
    private ValidationThresholdReports() {}

    public static ValidationThresholdReport buildValidationThresholdReport(String title, List<ValidationThreshold> items, Clock clock) {
        Map<String, List<ValidationThreshold>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<ValidationThreshold>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<ValidationThreshold> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new ValidationThresholdReport(title, totals, counts, clock.now());
    }
}
