package com.acme.finance.credit.exposure.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ExposureSlotReports {
    private ExposureSlotReports() {}

    public static ExposureSlotReport buildExposureSlotReport(String title, List<ExposureSlot> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ExposureSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ExposureSlotReport(title, totals, counts, clock.now());
    }
}
