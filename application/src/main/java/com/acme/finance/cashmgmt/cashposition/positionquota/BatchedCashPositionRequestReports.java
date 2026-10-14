package com.acme.finance.cashmgmt.cashposition.positionquota;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class BatchedCashPositionRequestReports {
    private BatchedCashPositionRequestReports() {}

    public static BatchedCashPositionRequestReport buildBatchedCashPositionRequestReport(String title, List<BatchedCashPositionRequest> items, Clock clock) {
        Map<String, List<BatchedCashPositionRequest>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<BatchedCashPositionRequest>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<BatchedCashPositionRequest> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new BatchedCashPositionRequestReport(title, totals, counts, clock.now());
    }
}
