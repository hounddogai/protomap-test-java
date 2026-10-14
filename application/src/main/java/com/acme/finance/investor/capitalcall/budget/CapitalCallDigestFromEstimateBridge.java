package com.acme.finance.investor.capitalcall.budget;

import com.acme.finance.investor.capitalcall.callestimate.PendingCapitalCallEstimate;
import com.acme.finance.investor.capitalcall.callestimate.PendingCapitalCallEstimatePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CapitalCallDigestFromEstimateBridge {
    private CapitalCallDigestFromEstimateBridge() {}

    public static Map<String, Double> summarizePendingCapitalCallEstimatesForDigest(List<PendingCapitalCallEstimate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingCapitalCallEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<CapitalCallDigest> deriveCapitalCallDigestsFromEstimate(List<PendingCapitalCallEstimate> items) {
        List<CapitalCallDigest> out = new ArrayList<>();
        for (PendingCapitalCallEstimate item : items) {
            CapitalCallDigest derived = CapitalCallDigests.newCapitalCallDigest(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double summarizeCapitalCallDigest(CapitalCallDigest item) {
        return PendingCapitalCallEstimatePolicies.pendingCapitalCallEstimateWeight(6, true);
    }
}
