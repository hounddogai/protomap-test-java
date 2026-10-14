package com.acme.finance.closeops.accrual.adjustment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class LegacyAccrualAdjustmentReports {
    private LegacyAccrualAdjustmentReports() {}

    public static LegacyAccrualAdjustmentReport buildLegacyAccrualAdjustmentReport(String title, List<LegacyAccrualAdjustment> items, Clock clock) {
        Map<String, List<LegacyAccrualAdjustment>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<LegacyAccrualAdjustment>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<LegacyAccrualAdjustment> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new LegacyAccrualAdjustmentReport(title, totals, counts, clock.now());
    }
}
