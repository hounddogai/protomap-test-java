package com.acme.finance.revrec.contract.contractbundle;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedContractProfileReports {
    private BatchedContractProfileReports() {}

    public static BatchedContractProfileReport buildBatchedContractProfileReport(String title, List<BatchedContractProfile> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (BatchedContractProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new BatchedContractProfileReport(title, totals, counts, clock.now());
    }
}
