package com.acme.finance.investor.capitalcall.rule;

import com.acme.finance.investor.allocation.estimate.AllocationEstimate;
import com.acme.finance.investor.allocation.estimate.AllocationForecastPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CapitalCallDraftFromEstimateBridge {
    private CapitalCallDraftFromEstimateBridge() {}

    public static Map<String, Double> summarizeAllocationEstimatesForDraft(List<AllocationEstimate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AllocationEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<CapitalCallDraft> deriveCapitalCallDraftsFromEstimate(List<AllocationEstimate> items) {
        List<CapitalCallDraft> out = new ArrayList<>();
        for (AllocationEstimate item : items) {
            CapitalCallDraft derived = CapitalCallDrafts.newCapitalCallDraft(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String resolveCapitalCallDraft(CapitalCallDraft item) {
        return AllocationForecastPolicies.classifyAllocationForecast(item.netExposure());
    }
}
