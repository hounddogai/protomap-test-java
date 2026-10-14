package com.acme.finance.taxops.taxlot.metric;

import com.acme.finance.taxops.filing.claim.FilingBundle;
import com.acme.finance.taxops.filing.claim.FilingClaimPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TaxLotMetricFromBundleBridge {
    private TaxLotMetricFromBundleBridge() {}

    public static Map<String, Double> summarizeFilingBundlesForMetric(List<FilingBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FilingBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<TaxLotMetric> deriveTaxLotMetricsFromBundle(List<FilingBundle> items) {
        List<TaxLotMetric> out = new ArrayList<>();
        for (FilingBundle item : items) {
            TaxLotMetric derived = TaxLotMetrics.newTaxLotMetric(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double planTaxLotMetric(TaxLotMetric item) {
        return FilingClaimPolicies.filingClaimWeight(9, true);
    }
}
