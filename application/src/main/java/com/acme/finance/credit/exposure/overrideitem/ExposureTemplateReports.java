package com.acme.finance.credit.exposure.overrideitem;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ExposureTemplateReports {
    private ExposureTemplateReports() {}

    public static ExposureTemplateReport buildExposureTemplateReport(String title, List<ExposureTemplate> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ExposureTemplate item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ExposureTemplateReport(title, totals, counts, clock.now());
    }
}
