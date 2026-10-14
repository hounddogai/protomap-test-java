package com.acme.finance.spendctl.spendlimit.exception;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class SpendLimitCheckpointReports {
    private SpendLimitCheckpointReports() {}

    public static SpendLimitCheckpointReport buildSpendLimitCheckpointReport(String title, List<SpendLimitCheckpoint> items, Clock clock) {
        Map<String, List<SpendLimitCheckpoint>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<SpendLimitCheckpoint>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<SpendLimitCheckpoint> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.measuredValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new SpendLimitCheckpointReport(title, totals, counts, clock.now());
    }
}
