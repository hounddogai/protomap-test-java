package com.acme.finance.taxops.taxreturn.group;

import com.acme.finance.taxops.nexus.checkpoint.NexusSummaryPolicies;
import com.acme.finance.taxops.nexus.checkpoint.TieredNexusEstimate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TaxReturnAdjustmentFromEstimateBridge {
    private TaxReturnAdjustmentFromEstimateBridge() {}

    public static Map<String, Double> summarizeTieredNexusEstimatesForAdjustment(List<TieredNexusEstimate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredNexusEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<TaxReturnAdjustment> deriveTaxReturnAdjustmentsFromEstimate(List<TieredNexusEstimate> items) {
        List<TaxReturnAdjustment> out = new ArrayList<>();
        for (TieredNexusEstimate item : items) {
            TaxReturnAdjustment derived = TaxReturnAdjustments.newTaxReturnAdjustment(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String rankTaxReturnAdjustment(TaxReturnAdjustment item) {
        return NexusSummaryPolicies.normalizeNexusSummaryCode(item.getCode());
    }
}
