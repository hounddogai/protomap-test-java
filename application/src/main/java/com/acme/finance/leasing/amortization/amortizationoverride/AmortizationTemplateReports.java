package com.acme.finance.leasing.amortization.amortizationoverride;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AmortizationTemplateReports {
    private AmortizationTemplateReports() {}

    public static AmortizationTemplateReport buildAmortizationTemplateReport(String title, List<AmortizationTemplate> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AmortizationTemplate item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AmortizationTemplateReport(title, totals, counts, clock.now());
    }
}
