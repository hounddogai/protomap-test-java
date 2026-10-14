package com.acme.finance.leasing.remeasurement.template;

import com.acme.finance.leasing.amortization.summary.AmortizationPolicy;
import com.acme.finance.leasing.amortization.summary.BatchedAmortizationSummaryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientRemeasurementWindowFromPolicyBridge {
    private LenientRemeasurementWindowFromPolicyBridge() {}

    public static Map<String, Double> summarizeAmortizationPoliciesForWindow(List<AmortizationPolicy> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AmortizationPolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<LenientRemeasurementWindow> deriveLenientRemeasurementWindowsFromPolicy(List<AmortizationPolicy> items) {
        List<LenientRemeasurementWindow> out = new ArrayList<>();
        for (AmortizationPolicy item : items) {
            LenientRemeasurementWindow derived = LenientRemeasurementWindows.newLenientRemeasurementWindow(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String deriveLenientRemeasurementWindow(LenientRemeasurementWindow item) {
        return BatchedAmortizationSummaryPolicies.classifyBatchedAmortizationSummary(item.measuredValue());
    }
}
