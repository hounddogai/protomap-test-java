package com.acme.finance.fpna.allocation.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedAllocationProfileReports {
    private CappedAllocationProfileReports() {}

    public static CappedAllocationProfileReport buildCappedAllocationProfileReport(String title, List<CappedAllocationProfile> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CappedAllocationProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CappedAllocationProfileReport(title, totals, counts, clock.now());
    }
}
