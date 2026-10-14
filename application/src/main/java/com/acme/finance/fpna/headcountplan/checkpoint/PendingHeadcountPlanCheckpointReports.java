package com.acme.finance.fpna.headcountplan.checkpoint;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class PendingHeadcountPlanCheckpointReports {
    private PendingHeadcountPlanCheckpointReports() {}

    public static PendingHeadcountPlanCheckpointReport buildPendingHeadcountPlanCheckpointReport(String title, List<PendingHeadcountPlanCheckpoint> items, Clock clock) {
        Map<String, List<PendingHeadcountPlanCheckpoint>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<PendingHeadcountPlanCheckpoint>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<PendingHeadcountPlanCheckpoint> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new PendingHeadcountPlanCheckpointReport(title, totals, counts, clock.now());
    }
}
