package com.acme.finance.credit.exposure.forecast;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ExposureEntryReports {
    private ExposureEntryReports() {}

    public static ExposureEntryReport buildExposureEntryReport(String title, List<ExposureEntry> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ExposureEntry item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ExposureEntryReport(title, totals, counts, clock.now());
    }
}
