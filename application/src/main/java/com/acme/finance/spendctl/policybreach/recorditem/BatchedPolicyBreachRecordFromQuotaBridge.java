package com.acme.finance.spendctl.policybreach.recorditem;

import com.acme.finance.spendctl.policybreach.rollup.RegionalPolicyBreachQuota;
import com.acme.finance.spendctl.policybreach.rollup.WeightedPolicyBreachMappingPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedPolicyBreachRecordFromQuotaBridge {
    private BatchedPolicyBreachRecordFromQuotaBridge() {}

    public static Map<String, Double> summarizeRegionalPolicyBreachQuotasForRecord(List<RegionalPolicyBreachQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalPolicyBreachQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedPolicyBreachRecord> deriveBatchedPolicyBreachRecordsFromQuota(List<RegionalPolicyBreachQuota> items) {
        List<BatchedPolicyBreachRecord> out = new ArrayList<>();
        for (RegionalPolicyBreachQuota item : items) {
            BatchedPolicyBreachRecord derived = BatchedPolicyBreachRecords.newBatchedPolicyBreachRecord(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String rankBatchedPolicyBreachRecord(BatchedPolicyBreachRecord item) {
        return WeightedPolicyBreachMappingPolicies.classifyWeightedPolicyBreachMapping(item.projectedExposure());
    }
}
