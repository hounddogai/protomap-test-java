package com.acme.finance.fpna.allocation.overrideitem;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationReviewReports {
    private AllocationReviewReports() {}

    public static AllocationReviewReport buildAllocationReviewReport(String title, List<AllocationReview> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AllocationReview item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AllocationReviewReport(title, totals, counts, clock.now());
    }
}
