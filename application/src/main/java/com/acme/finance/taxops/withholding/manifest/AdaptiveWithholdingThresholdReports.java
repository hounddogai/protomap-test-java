package com.acme.finance.taxops.withholding.manifest;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveWithholdingThresholdReports {
    private AdaptiveWithholdingThresholdReports() {}

    public static AdaptiveWithholdingThresholdReport buildAdaptiveWithholdingThresholdReport(String title, List<AdaptiveWithholdingThreshold> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AdaptiveWithholdingThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AdaptiveWithholdingThresholdReport(title, totals, counts, clock.now());
    }
}
