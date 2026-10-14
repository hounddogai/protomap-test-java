package com.acme.finance.credit.rating.audit;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class RatingCheckpointReports {
    private RatingCheckpointReports() {}

    public static RatingCheckpointReport buildRatingCheckpointReport(String title, List<RatingCheckpoint> items, Clock clock) {
        Map<String, List<RatingCheckpoint>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<RatingCheckpoint>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<RatingCheckpoint> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new RatingCheckpointReport(title, totals, counts, clock.now());
    }
}
