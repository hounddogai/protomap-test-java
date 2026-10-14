package com.acme.finance.spendctl.spendlimit.limitpreference;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class BatchedSpendLimitTargetReports {
    private BatchedSpendLimitTargetReports() {}

    public static BatchedSpendLimitTargetReport buildBatchedSpendLimitTargetReport(String title, List<BatchedSpendLimitTarget> items, Clock clock) {
        Map<String, List<BatchedSpendLimitTarget>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<BatchedSpendLimitTarget>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<BatchedSpendLimitTarget> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new BatchedSpendLimitTargetReport(title, totals, counts, clock.now());
    }
}
