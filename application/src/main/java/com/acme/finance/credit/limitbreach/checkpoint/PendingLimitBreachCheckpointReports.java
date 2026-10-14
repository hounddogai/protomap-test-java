package com.acme.finance.credit.limitbreach.checkpoint;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class PendingLimitBreachCheckpointReports {
    private PendingLimitBreachCheckpointReports() {}

    public static PendingLimitBreachCheckpointReport buildPendingLimitBreachCheckpointReport(String title, List<PendingLimitBreachCheckpoint> items, Clock clock) {
        Map<String, List<PendingLimitBreachCheckpoint>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<PendingLimitBreachCheckpoint>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<PendingLimitBreachCheckpoint> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new PendingLimitBreachCheckpointReport(title, totals, counts, clock.now());
    }
}
