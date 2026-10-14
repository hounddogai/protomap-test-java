package com.acme.finance.fpna.planversion.slot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class LenientPlanVersionAdjustmentReports {
    private LenientPlanVersionAdjustmentReports() {}

    public static LenientPlanVersionAdjustmentReport buildLenientPlanVersionAdjustmentReport(String title, List<LenientPlanVersionAdjustment> items, Clock clock) {
        Map<String, List<LenientPlanVersionAdjustment>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<LenientPlanVersionAdjustment>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<LenientPlanVersionAdjustment> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new LenientPlanVersionAdjustmentReport(title, totals, counts, clock.now());
    }
}
