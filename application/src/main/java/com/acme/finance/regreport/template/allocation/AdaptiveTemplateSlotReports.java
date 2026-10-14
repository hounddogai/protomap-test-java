package com.acme.finance.regreport.template.allocation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class AdaptiveTemplateSlotReports {
    private AdaptiveTemplateSlotReports() {}

    public static AdaptiveTemplateSlotReport buildAdaptiveTemplateSlotReport(String title, List<AdaptiveTemplateSlot> items, Clock clock) {
        Map<String, List<AdaptiveTemplateSlot>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<AdaptiveTemplateSlot>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<AdaptiveTemplateSlot> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new AdaptiveTemplateSlotReport(title, totals, counts, clock.now());
    }
}
