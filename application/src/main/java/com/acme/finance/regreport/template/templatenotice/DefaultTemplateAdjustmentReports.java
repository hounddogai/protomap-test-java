package com.acme.finance.regreport.template.templatenotice;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultTemplateAdjustmentReports {
    private DefaultTemplateAdjustmentReports() {}

    public static DefaultTemplateAdjustmentReport buildDefaultTemplateAdjustmentReport(String title, List<DefaultTemplateAdjustment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (DefaultTemplateAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new DefaultTemplateAdjustmentReport(title, totals, counts, clock.now());
    }
}
