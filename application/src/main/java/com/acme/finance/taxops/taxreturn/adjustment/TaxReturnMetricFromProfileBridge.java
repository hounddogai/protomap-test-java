package com.acme.finance.taxops.taxreturn.adjustment;

import com.acme.finance.taxops.nexus.plan.NexusProfile;
import com.acme.finance.taxops.nexus.plan.NexusProfilePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TaxReturnMetricFromProfileBridge {
    private TaxReturnMetricFromProfileBridge() {}

    public static Map<String, Double> summarizeNexusProfilesForMetric(List<NexusProfile> items) {
        Map<String, Double> totals = new HashMap<>();
        for (NexusProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<TaxReturnMetric> deriveTaxReturnMetricsFromProfile(List<NexusProfile> items) {
        List<TaxReturnMetric> out = new ArrayList<>();
        for (NexusProfile item : items) {
            TaxReturnMetric derived = TaxReturnMetrics.newTaxReturnMetric(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String assignTaxReturnMetric(TaxReturnMetric item) {
        return NexusProfilePolicies.normalizeNexusProfileCode(item.getCode());
    }
}
