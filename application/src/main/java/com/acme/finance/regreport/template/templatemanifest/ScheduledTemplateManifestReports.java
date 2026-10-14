package com.acme.finance.regreport.template.templatemanifest;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledTemplateManifestReports {
    private ScheduledTemplateManifestReports() {}

    public static ScheduledTemplateManifestReport buildScheduledTemplateManifestReport(String title, List<ScheduledTemplateManifest> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ScheduledTemplateManifest item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ScheduledTemplateManifestReport(title, totals, counts, clock.now());
    }
}
