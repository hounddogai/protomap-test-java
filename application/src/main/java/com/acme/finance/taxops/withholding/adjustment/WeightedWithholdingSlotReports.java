package com.acme.finance.taxops.withholding.adjustment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class WeightedWithholdingSlotReports {
    private WeightedWithholdingSlotReports() {}

    public static WeightedWithholdingSlotReport buildWeightedWithholdingSlotReport(String title, List<WeightedWithholdingSlot> items, Clock clock) {
        Map<String, List<WeightedWithholdingSlot>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<WeightedWithholdingSlot>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<WeightedWithholdingSlot> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.measuredValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new WeightedWithholdingSlotReport(title, totals, counts, clock.now());
    }
}
