package com.acme.finance.taxops.taxlot.audit;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedTaxLotMetricReports {
    private BatchedTaxLotMetricReports() {}

    public static BatchedTaxLotMetricReport buildBatchedTaxLotMetricReport(String title, List<BatchedTaxLotMetric> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (BatchedTaxLotMetric item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new BatchedTaxLotMetricReport(title, totals, counts, clock.now());
    }
}
