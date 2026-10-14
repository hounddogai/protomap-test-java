package com.acme.finance.cashmgmt.cashposition.positionrule;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class BatchedCashPositionAdjustmentReports {
    private BatchedCashPositionAdjustmentReports() {}

    public static BatchedCashPositionAdjustmentReport buildBatchedCashPositionAdjustmentReport(String title, List<BatchedCashPositionAdjustment> items, Clock clock) {
        Map<String, List<BatchedCashPositionAdjustment>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<BatchedCashPositionAdjustment>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<BatchedCashPositionAdjustment> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new BatchedCashPositionAdjustmentReport(title, totals, counts, clock.now());
    }
}
