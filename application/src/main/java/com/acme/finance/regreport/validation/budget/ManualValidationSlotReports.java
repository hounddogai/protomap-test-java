package com.acme.finance.regreport.validation.budget;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class ManualValidationSlotReports {
    private ManualValidationSlotReports() {}

    public static ManualValidationSlotReport buildManualValidationSlotReport(String title, List<ManualValidationSlot> items, Clock clock) {
        Map<String, List<ManualValidationSlot>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<ManualValidationSlot>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<ManualValidationSlot> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new ManualValidationSlotReport(title, totals, counts, clock.now());
    }
}
