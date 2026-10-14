package com.acme.finance.taxops.filing.filingadjustment;

import com.acme.finance.taxops.taxlot.audit.BatchedTaxLotMetric;
import com.acme.finance.taxops.taxlot.audit.TaxLotDigestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalFilingBaselineFromMetricBridge {
    private RegionalFilingBaselineFromMetricBridge() {}

    public static Map<String, Double> summarizeBatchedTaxLotMetricsForBaseline(List<BatchedTaxLotMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedTaxLotMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalFilingBaseline> deriveRegionalFilingBaselinesFromMetric(List<BatchedTaxLotMetric> items) {
        List<RegionalFilingBaseline> out = new ArrayList<>();
        for (BatchedTaxLotMetric item : items) {
            RegionalFilingBaseline derived = RegionalFilingBaselines.newRegionalFilingBaseline(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileRegionalFilingBaseline(RegionalFilingBaseline item) {
        return TaxLotDigestPolicies.classifyTaxLotDigest(item.projectedExposure());
    }
}
