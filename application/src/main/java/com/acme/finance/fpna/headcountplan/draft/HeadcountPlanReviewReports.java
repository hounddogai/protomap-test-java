package com.acme.finance.fpna.headcountplan.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class HeadcountPlanReviewReports {
    private HeadcountPlanReviewReports() {}

    public static HeadcountPlanReviewReport buildHeadcountPlanReviewReport(String title, List<HeadcountPlanReview> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (HeadcountPlanReview item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new HeadcountPlanReviewReport(title, totals, counts, clock.now());
    }
}
