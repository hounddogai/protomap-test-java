package com.acme.finance.taxops.nexus.overrideitem;

import com.acme.finance.taxops.taxlot.allocation.TaxLotSummary;
import com.acme.finance.taxops.taxlot.allocation.TaxLotSummaryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class NexusOverrideFromSummaryBridge {
    private NexusOverrideFromSummaryBridge() {}

    public static Map<String, Double> summarizeTaxLotSummariesForOverride(List<TaxLotSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TaxLotSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<NexusOverride> deriveNexusOverridesFromSummary(List<TaxLotSummary> items) {
        List<NexusOverride> out = new ArrayList<>();
        for (TaxLotSummary item : items) {
            NexusOverride derived = NexusOverrides.newNexusOverride(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String resolveNexusOverride(NexusOverride item) {
        return TaxLotSummaryPolicies.taxLotSummaryBucket(item.effectiveExposure());
    }
}
