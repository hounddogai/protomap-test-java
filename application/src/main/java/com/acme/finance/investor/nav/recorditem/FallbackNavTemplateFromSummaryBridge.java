package com.acme.finance.investor.nav.recorditem;

import com.acme.finance.investor.distribution.mapping.DistributionBudgetPolicies;
import com.acme.finance.investor.distribution.mapping.StrictDistributionSummary;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackNavTemplateFromSummaryBridge {
    private FallbackNavTemplateFromSummaryBridge() {}

    public static Map<String, Double> summarizeStrictDistributionSummariesForTemplate(List<StrictDistributionSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictDistributionSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackNavTemplate> deriveFallbackNavTemplatesFromSummary(List<StrictDistributionSummary> items) {
        List<FallbackNavTemplate> out = new ArrayList<>();
        for (StrictDistributionSummary item : items) {
            FallbackNavTemplate derived = FallbackNavTemplates.newFallbackNavTemplate(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String computeFallbackNavTemplate(FallbackNavTemplate item) {
        return DistributionBudgetPolicies.classifyDistributionBudget(item.projectedVolume());
    }
}
