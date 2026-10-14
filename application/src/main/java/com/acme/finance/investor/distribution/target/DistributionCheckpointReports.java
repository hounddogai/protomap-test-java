package com.acme.finance.investor.distribution.target;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class DistributionCheckpointReports {
    private DistributionCheckpointReports() {}

    public static DistributionCheckpointReport buildDistributionCheckpointReport(String title, List<DistributionCheckpoint> items, Clock clock) {
        Map<String, List<DistributionCheckpoint>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<DistributionCheckpoint>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<DistributionCheckpoint> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new DistributionCheckpointReport(title, totals, counts, clock.now());
    }
}
