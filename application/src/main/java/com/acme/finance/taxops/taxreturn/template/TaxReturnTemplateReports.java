package com.acme.finance.taxops.taxreturn.template;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TaxReturnTemplateReports {
    private TaxReturnTemplateReports() {}

    public static TaxReturnTemplateReport buildTaxReturnTemplateReport(String title, List<TaxReturnTemplate> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TaxReturnTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TaxReturnTemplateReport(title, totals, counts, clock.now());
    }
}
