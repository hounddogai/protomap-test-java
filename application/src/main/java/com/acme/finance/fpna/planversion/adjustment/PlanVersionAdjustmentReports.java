package com.acme.finance.fpna.planversion.adjustment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class PlanVersionAdjustmentReports {
    private PlanVersionAdjustmentReports() {}

    public static PlanVersionAdjustmentReport buildPlanVersionAdjustmentReport(String title, List<PlanVersionAdjustment> items, Clock clock) {
        Map<String, List<PlanVersionAdjustment>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<PlanVersionAdjustment>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<PlanVersionAdjustment> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new PlanVersionAdjustmentReport(title, totals, counts, clock.now());
    }
}
