package com.acme.finance.taxops.provision.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ProvisionReviewReports {
    private ProvisionReviewReports() {}

    public static ProvisionReviewReport buildProvisionReviewReport(String title, List<ProvisionReview> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ProvisionReview item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ProvisionReviewReport(title, totals, counts, clock.now());
    }
}
