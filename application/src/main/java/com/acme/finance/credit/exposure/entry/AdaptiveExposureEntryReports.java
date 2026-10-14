package com.acme.finance.credit.exposure.entry;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveExposureEntryReports {
    private AdaptiveExposureEntryReports() {}

    public static AdaptiveExposureEntryReport buildAdaptiveExposureEntryReport(String title, List<AdaptiveExposureEntry> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AdaptiveExposureEntry item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AdaptiveExposureEntryReport(title, totals, counts, clock.now());
    }
}
