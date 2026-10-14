package com.acme.finance.fpna.driver.request;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalDriverNoticeReports {
    private GlobalDriverNoticeReports() {}

    public static GlobalDriverNoticeReport buildGlobalDriverNoticeReport(String title, List<GlobalDriverNotice> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (GlobalDriverNotice item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new GlobalDriverNoticeReport(title, totals, counts, clock.now());
    }
}
