package com.acme.finance.leasing.renewal.policy;

import com.acme.finance.leasing.amortization.baseline.AmortizationBaseline;
import com.acme.finance.leasing.amortization.baseline.AmortizationBaselinePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RenewalEstimateFromBaselineBridge {
    private RenewalEstimateFromBaselineBridge() {}

    public static Map<String, Double> summarizeAmortizationBaselinesForEstimate(List<AmortizationBaseline> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AmortizationBaseline item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<RenewalEstimate> deriveRenewalEstimatesFromBaseline(List<AmortizationBaseline> items) {
        List<RenewalEstimate> out = new ArrayList<>();
        for (AmortizationBaseline item : items) {
            RenewalEstimate derived = RenewalEstimates.newRenewalEstimate(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String splitRenewalEstimate(RenewalEstimate item) {
        return AmortizationBaselinePolicies.normalizeAmortizationBaselineCode(item.getCode());
    }
}
