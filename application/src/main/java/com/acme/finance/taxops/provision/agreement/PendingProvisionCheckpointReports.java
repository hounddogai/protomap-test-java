package com.acme.finance.taxops.provision.agreement;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class PendingProvisionCheckpointReports {
    private PendingProvisionCheckpointReports() {}

    public static PendingProvisionCheckpointReport buildPendingProvisionCheckpointReport(String title, List<PendingProvisionCheckpoint> items, Clock clock) {
        Map<String, List<PendingProvisionCheckpoint>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<PendingProvisionCheckpoint>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<PendingProvisionCheckpoint> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new PendingProvisionCheckpointReport(title, totals, counts, clock.now());
    }
}
