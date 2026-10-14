package com.acme.finance.regreport.validation.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackValidationSnapshotReports {
    private FallbackValidationSnapshotReports() {}

    public static FallbackValidationSnapshotReport buildFallbackValidationSnapshotReport(String title, List<FallbackValidationSnapshot> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (FallbackValidationSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new FallbackValidationSnapshotReport(title, totals, counts, clock.now());
    }
}
