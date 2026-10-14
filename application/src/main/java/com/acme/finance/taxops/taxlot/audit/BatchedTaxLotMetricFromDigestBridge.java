package com.acme.finance.taxops.taxlot.audit;

import com.acme.finance.taxops.withholding.template.FallbackWithholdingDigest;
import com.acme.finance.taxops.withholding.template.WithholdingTemplatePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedTaxLotMetricFromDigestBridge {
    private BatchedTaxLotMetricFromDigestBridge() {}

    public static Map<String, Double> summarizeFallbackWithholdingDigestsForMetric(List<FallbackWithholdingDigest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackWithholdingDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedTaxLotMetric> deriveBatchedTaxLotMetricsFromDigest(List<FallbackWithholdingDigest> items) {
        List<BatchedTaxLotMetric> out = new ArrayList<>();
        for (FallbackWithholdingDigest item : items) {
            BatchedTaxLotMetric derived = BatchedTaxLotMetrics.newBatchedTaxLotMetric(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planBatchedTaxLotMetric(BatchedTaxLotMetric item) {
        return WithholdingTemplatePolicies.classifyWithholdingTemplate(item.weightedValue());
    }
}
