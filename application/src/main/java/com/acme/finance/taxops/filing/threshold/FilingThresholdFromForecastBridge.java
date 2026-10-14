package com.acme.finance.taxops.filing.threshold;

import com.acme.finance.taxops.taxreturn.group.TaxReturnForecast;
import com.acme.finance.taxops.taxreturn.group.TaxReturnGroupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FilingThresholdFromForecastBridge {
    private FilingThresholdFromForecastBridge() {}

    public static Map<String, Double> summarizeTaxReturnForecastsForThreshold(List<TaxReturnForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TaxReturnForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<FilingThreshold> deriveFilingThresholdsFromForecast(List<TaxReturnForecast> items) {
        List<FilingThreshold> out = new ArrayList<>();
        for (TaxReturnForecast item : items) {
            FilingThreshold derived = FilingThresholds.newFilingThreshold(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String matchFilingThreshold(FilingThreshold item) {
        return TaxReturnGroupPolicies.taxReturnGroupBucket(item.weightedTotal());
    }
}
