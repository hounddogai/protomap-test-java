package com.acme.finance.taxops.filing.adjustment;

import com.acme.finance.taxops.taxreturn.score.TaxReturnThreshold;
import com.acme.finance.taxops.taxreturn.score.TaxReturnThresholdPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FilingVarianceFromThresholdBridge {
    private FilingVarianceFromThresholdBridge() {}

    public static Map<String, Double> summarizeTaxReturnThresholdsForVariance(List<TaxReturnThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TaxReturnThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<FilingVariance> deriveFilingVariancesFromThreshold(List<TaxReturnThreshold> items) {
        List<FilingVariance> out = new ArrayList<>();
        for (TaxReturnThreshold item : items) {
            FilingVariance derived = FilingVariances.newFilingVariance(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String projectFilingVariance(FilingVariance item) {
        return TaxReturnThresholdPolicies.taxReturnThresholdBucket(item.netExposure());
    }
}
