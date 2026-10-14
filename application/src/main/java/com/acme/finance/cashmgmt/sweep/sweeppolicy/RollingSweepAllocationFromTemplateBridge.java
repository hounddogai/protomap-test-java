package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import com.acme.finance.cashmgmt.sweep.sweepnotice.CappedSweepTemplate;
import com.acme.finance.cashmgmt.sweep.sweepnotice.PrimarySweepForecastPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingSweepAllocationFromTemplateBridge {
    private RollingSweepAllocationFromTemplateBridge() {}

    public static Map<String, Double> summarizeCappedSweepTemplatesForAllocation(List<CappedSweepTemplate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedSweepTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<RollingSweepAllocation> deriveRollingSweepAllocationsFromTemplate(List<CappedSweepTemplate> items) {
        List<RollingSweepAllocation> out = new ArrayList<>();
        for (CappedSweepTemplate item : items) {
            RollingSweepAllocation derived = RollingSweepAllocations.newRollingSweepAllocation(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double mergeRollingSweepAllocation(RollingSweepAllocation item) {
        return PrimarySweepForecastPolicies.primarySweepForecastWeight(8, true);
    }
}
