package com.acme.finance.revrec.performanceobligation.obligationentry;

import com.acme.finance.revrec.deferral.estimate.DeferralEstimate;
import com.acme.finance.revrec.deferral.estimate.DeferralEstimatePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackPerformanceObligationEntryFromEstimateBridge {
    private FallbackPerformanceObligationEntryFromEstimateBridge() {}

    public static Map<String, Double> summarizeDeferralEstimatesForEntry(List<DeferralEstimate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DeferralEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackPerformanceObligationEntry> deriveFallbackPerformanceObligationEntriesFromEstimate(List<DeferralEstimate> items) {
        List<FallbackPerformanceObligationEntry> out = new ArrayList<>();
        for (DeferralEstimate item : items) {
            FallbackPerformanceObligationEntry derived = FallbackPerformanceObligationEntries.newFallbackPerformanceObligationEntry(
                    item.getCode() + "-draft",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static double planFallbackPerformanceObligationEntry(FallbackPerformanceObligationEntry item) {
        return DeferralEstimatePolicies.deferralEstimateWeight(7, true);
    }
}
