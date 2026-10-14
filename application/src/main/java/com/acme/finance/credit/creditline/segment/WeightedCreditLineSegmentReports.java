package com.acme.finance.credit.creditline.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedCreditLineSegmentReports {
    private WeightedCreditLineSegmentReports() {}

    public static WeightedCreditLineSegmentReport buildWeightedCreditLineSegmentReport(String title, List<WeightedCreditLineSegment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (WeightedCreditLineSegment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new WeightedCreditLineSegmentReport(title, totals, counts, clock.now());
    }
}
