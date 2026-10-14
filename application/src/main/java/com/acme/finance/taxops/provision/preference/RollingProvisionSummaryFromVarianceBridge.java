package com.acme.finance.taxops.provision.preference;

import com.acme.finance.taxops.filing.entry.DefaultFilingVariance;
import com.acme.finance.taxops.filing.entry.FilingEntryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingProvisionSummaryFromVarianceBridge {
    private RollingProvisionSummaryFromVarianceBridge() {}

    public static Map<String, Double> summarizeDefaultFilingVariancesForSummary(List<DefaultFilingVariance> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DefaultFilingVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<RollingProvisionSummary> deriveRollingProvisionSummariesFromVariance(List<DefaultFilingVariance> items) {
        List<RollingProvisionSummary> out = new ArrayList<>();
        for (DefaultFilingVariance item : items) {
            RollingProvisionSummary derived = RollingProvisionSummaries.newRollingProvisionSummary(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double classifyRollingProvisionSummaryExtra(RollingProvisionSummary item) {
        return FilingEntryPolicies.filingEntryWeight(6, true);
    }
}
