package com.acme.finance.closeops.accrual.accrualassignment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AccrualTemplateReports {
    private AccrualTemplateReports() {}

    public static AccrualTemplateReport buildAccrualTemplateReport(String title, List<AccrualTemplate> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AccrualTemplate item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AccrualTemplateReport(title, totals, counts, clock.now());
    }
}
