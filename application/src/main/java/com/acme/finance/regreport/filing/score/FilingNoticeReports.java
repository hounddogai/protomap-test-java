package com.acme.finance.regreport.filing.score;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FilingNoticeReports {
    private FilingNoticeReports() {}

    public static FilingNoticeReport buildFilingNoticeReport(String title, List<FilingNotice> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (FilingNotice item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new FilingNoticeReport(title, totals, counts, clock.now());
    }
}
