package com.acme.finance.spendctl.policybreach.breachforecast;

import com.acme.finance.spendctl.vendorspend.variance.ManualVendorSpendVariance;
import com.acme.finance.spendctl.vendorspend.variance.VendorSpendSegmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultPolicyBreachForecastFromVarianceBridge {
    private DefaultPolicyBreachForecastFromVarianceBridge() {}

    public static Map<String, Double> summarizeManualVendorSpendVariancesForForecast(List<ManualVendorSpendVariance> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualVendorSpendVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultPolicyBreachForecast> deriveDefaultPolicyBreachForecastsFromVariance(List<ManualVendorSpendVariance> items) {
        List<DefaultPolicyBreachForecast> out = new ArrayList<>();
        for (ManualVendorSpendVariance item : items) {
            DefaultPolicyBreachForecast derived = DefaultPolicyBreachForecasts.newDefaultPolicyBreachForecast(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignDefaultPolicyBreachForecast(DefaultPolicyBreachForecast item) {
        return VendorSpendSegmentPolicies.vendorSpendSegmentBucket(item.effectiveTotal());
    }
}
