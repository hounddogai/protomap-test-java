package com.acme.finance.fpna.driver.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DriverReviewReports {
    private DriverReviewReports() {}

    public static DriverReviewReport buildDriverReviewReport(String title, List<DriverReview> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (DriverReview item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new DriverReviewReport(title, totals, counts, clock.now());
    }
}
