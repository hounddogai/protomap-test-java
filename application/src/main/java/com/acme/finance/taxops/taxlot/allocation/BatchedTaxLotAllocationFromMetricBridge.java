package com.acme.finance.taxops.taxlot.allocation;

import com.acme.finance.taxops.taxlot.audit.BatchedTaxLotMetric;
import com.acme.finance.taxops.taxlot.audit.LegacyTaxLotSegmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedTaxLotAllocationFromMetricBridge {
    private BatchedTaxLotAllocationFromMetricBridge() {}

    public static Map<String, Double> summarizeBatchedTaxLotMetricsForAllocation(List<BatchedTaxLotMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedTaxLotMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedTaxLotAllocation> deriveBatchedTaxLotAllocationsFromMetric(List<BatchedTaxLotMetric> items) {
        List<BatchedTaxLotAllocation> out = new ArrayList<>();
        for (BatchedTaxLotMetric item : items) {
            BatchedTaxLotAllocation derived = BatchedTaxLotAllocations.newBatchedTaxLotAllocation(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String allocateBatchedTaxLotAllocation(BatchedTaxLotAllocation item) {
        return LegacyTaxLotSegmentPolicies.legacyTaxLotSegmentBucket(item.weightedLoad());
    }
}
