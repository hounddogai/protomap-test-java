package com.acme.finance.taxops.nexus.schedule;

import com.acme.finance.taxops.taxlot.batch.DefaultTaxLotVariance;
import com.acme.finance.taxops.taxlot.batch.TaxLotRulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackNexusSegmentFromVarianceBridge {
    private FallbackNexusSegmentFromVarianceBridge() {}

    public static Map<String, Double> summarizeDefaultTaxLotVariancesForSegment(List<DefaultTaxLotVariance> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DefaultTaxLotVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackNexusSegment> deriveFallbackNexusSegmentsFromVariance(List<DefaultTaxLotVariance> items) {
        List<FallbackNexusSegment> out = new ArrayList<>();
        for (DefaultTaxLotVariance item : items) {
            FallbackNexusSegment derived = FallbackNexusSegments.newFallbackNexusSegment(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double balanceFallbackNexusSegment(FallbackNexusSegment item) {
        return TaxLotRulePolicies.taxLotRuleWeight(6, true);
    }
}
