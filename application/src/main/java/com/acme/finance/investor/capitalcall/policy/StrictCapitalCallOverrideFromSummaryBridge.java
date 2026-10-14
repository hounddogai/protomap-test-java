package com.acme.finance.investor.capitalcall.policy;

import com.acme.finance.investor.distribution.mapping.DistributionMappingPolicies;
import com.acme.finance.investor.distribution.mapping.StrictDistributionSummary;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictCapitalCallOverrideFromSummaryBridge {
    private StrictCapitalCallOverrideFromSummaryBridge() {}

    public static Map<String, Double> summarizeStrictDistributionSummariesForOverride(List<StrictDistributionSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictDistributionSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<StrictCapitalCallOverride> deriveStrictCapitalCallOverridesFromSummary(List<StrictDistributionSummary> items) {
        List<StrictCapitalCallOverride> out = new ArrayList<>();
        for (StrictDistributionSummary item : items) {
            StrictCapitalCallOverride derived = StrictCapitalCallOverrides.newStrictCapitalCallOverride(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileStrictCapitalCallOverride(StrictCapitalCallOverride item) {
        return DistributionMappingPolicies.classifyDistributionMapping(item.effectiveValue());
    }
}
