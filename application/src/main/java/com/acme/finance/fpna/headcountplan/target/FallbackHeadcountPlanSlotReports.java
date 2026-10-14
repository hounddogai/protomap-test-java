package com.acme.finance.fpna.headcountplan.target;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class FallbackHeadcountPlanSlotReports {
    private FallbackHeadcountPlanSlotReports() {}

    public static FallbackHeadcountPlanSlotReport buildFallbackHeadcountPlanSlotReport(String title, List<FallbackHeadcountPlanSlot> items, Clock clock) {
        Map<String, List<FallbackHeadcountPlanSlot>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<FallbackHeadcountPlanSlot>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<FallbackHeadcountPlanSlot> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.measuredValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new FallbackHeadcountPlanSlotReport(title, totals, counts, clock.now());
    }
}
