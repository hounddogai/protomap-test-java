package com.acme.finance.credit.limitbreach.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LimitBreachNoticeReports {
    private LimitBreachNoticeReports() {}

    public static LimitBreachNoticeReport buildLimitBreachNoticeReport(String title, List<LimitBreachNotice> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LimitBreachNotice item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LimitBreachNoticeReport(title, totals, counts, clock.now());
    }
}
