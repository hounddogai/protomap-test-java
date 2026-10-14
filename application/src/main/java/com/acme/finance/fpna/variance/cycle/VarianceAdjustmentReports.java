package com.acme.finance.fpna.variance.cycle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class VarianceAdjustmentReports {
    private VarianceAdjustmentReports() {}

    public static VarianceAdjustmentReport buildVarianceAdjustmentReport(String title, List<VarianceAdjustment> items, Clock clock) {
        Map<String, List<VarianceAdjustment>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<VarianceAdjustment>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<VarianceAdjustment> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new VarianceAdjustmentReport(title, totals, counts, clock.now());
    }
}
