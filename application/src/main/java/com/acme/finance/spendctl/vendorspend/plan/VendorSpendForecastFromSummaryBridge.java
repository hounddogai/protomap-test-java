package com.acme.finance.spendctl.vendorspend.plan;

import com.acme.finance.spendctl.policybreach.assignment.LegacyPolicyBreachCyclePolicies;
import com.acme.finance.spendctl.policybreach.assignment.WeightedPolicyBreachSummary;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class VendorSpendForecastFromSummaryBridge {
    private VendorSpendForecastFromSummaryBridge() {}

    public static Map<String, Double> summarizeWeightedPolicyBreachSummariesForForecast(List<WeightedPolicyBreachSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WeightedPolicyBreachSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<VendorSpendForecast> deriveVendorSpendForecastsFromSummary(List<WeightedPolicyBreachSummary> items) {
        List<VendorSpendForecast> out = new ArrayList<>();
        for (WeightedPolicyBreachSummary item : items) {
            VendorSpendForecast derived = VendorSpendForecasts.newVendorSpendForecast(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String settleVendorSpendForecast(VendorSpendForecast item) {
        return LegacyPolicyBreachCyclePolicies.legacyPolicyBreachCycleBucket(item.measuredValue());
    }
}
