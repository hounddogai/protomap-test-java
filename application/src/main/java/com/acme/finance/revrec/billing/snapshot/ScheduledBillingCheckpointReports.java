package com.acme.finance.revrec.billing.snapshot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class ScheduledBillingCheckpointReports {
    private ScheduledBillingCheckpointReports() {}

    public static ScheduledBillingCheckpointReport buildScheduledBillingCheckpointReport(String title, List<ScheduledBillingCheckpoint> items, Clock clock) {
        Map<String, List<ScheduledBillingCheckpoint>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<ScheduledBillingCheckpoint>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<ScheduledBillingCheckpoint> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new ScheduledBillingCheckpointReport(title, totals, counts, clock.now());
    }
}
