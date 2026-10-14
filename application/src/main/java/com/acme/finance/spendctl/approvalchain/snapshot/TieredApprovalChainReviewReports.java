package com.acme.finance.spendctl.approvalchain.snapshot;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredApprovalChainReviewReports {
    private TieredApprovalChainReviewReports() {}

    public static TieredApprovalChainReviewReport buildTieredApprovalChainReviewReport(String title, List<TieredApprovalChainReview> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TieredApprovalChainReview item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TieredApprovalChainReviewReport(title, totals, counts, clock.now());
    }
}
