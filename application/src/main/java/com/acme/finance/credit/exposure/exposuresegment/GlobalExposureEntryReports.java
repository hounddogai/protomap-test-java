package com.acme.finance.credit.exposure.exposuresegment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalExposureEntryReports {
    private GlobalExposureEntryReports() {}

    public static GlobalExposureEntryReport buildGlobalExposureEntryReport(String title, List<GlobalExposureEntry> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (GlobalExposureEntry item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new GlobalExposureEntryReport(title, totals, counts, clock.now());
    }
}
