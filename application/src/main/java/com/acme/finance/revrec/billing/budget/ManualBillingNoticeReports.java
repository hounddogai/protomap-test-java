package com.acme.finance.revrec.billing.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualBillingNoticeReports {
    private ManualBillingNoticeReports() {}

    public static ManualBillingNoticeReport buildManualBillingNoticeReport(String title, List<ManualBillingNotice> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ManualBillingNotice item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ManualBillingNoticeReport(title, totals, counts, clock.now());
    }
}
