package com.acme.finance.taxops.withholding.schedule;

import com.acme.finance.taxops.taxreturn.returngroup.RollingTaxReturnGroupPolicies;
import com.acme.finance.taxops.taxreturn.returngroup.TaxReturnVariance;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedWithholdingBundleFromVarianceBridge {
    private WeightedWithholdingBundleFromVarianceBridge() {}

    public static Map<String, Double> summarizeTaxReturnVariancesForBundle(List<TaxReturnVariance> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TaxReturnVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedWithholdingBundle> deriveWeightedWithholdingBundlesFromVariance(List<TaxReturnVariance> items) {
        List<WeightedWithholdingBundle> out = new ArrayList<>();
        for (TaxReturnVariance item : items) {
            WeightedWithholdingBundle derived = WeightedWithholdingBundles.newWeightedWithholdingBundle(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planWeightedWithholdingBundle(WeightedWithholdingBundle item) {
        return RollingTaxReturnGroupPolicies.rollingTaxReturnGroupBucket(item.weightedLoad());
    }
}
