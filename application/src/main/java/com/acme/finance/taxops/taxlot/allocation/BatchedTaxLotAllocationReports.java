package com.acme.finance.taxops.taxlot.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedTaxLotAllocationReports {
    private BatchedTaxLotAllocationReports() {}

    public static BatchedTaxLotAllocationReport buildBatchedTaxLotAllocationReport(String title, List<BatchedTaxLotAllocation> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (BatchedTaxLotAllocation item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new BatchedTaxLotAllocationReport(title, totals, counts, clock.now());
    }
}
