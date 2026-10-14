package com.acme.finance.taxops.taxreturn.batch;

import com.acme.finance.taxops.taxreturn.plan.PendingTaxReturnRecord;
import com.acme.finance.taxops.taxreturn.plan.PendingTaxReturnRecordPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackTaxReturnBatchFromRecordBridge {
    private FallbackTaxReturnBatchFromRecordBridge() {}

    public static Map<String, Double> summarizePendingTaxReturnRecordsForBatch(List<PendingTaxReturnRecord> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingTaxReturnRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackTaxReturnBatch> deriveFallbackTaxReturnBatchesFromRecord(List<PendingTaxReturnRecord> items) {
        List<FallbackTaxReturnBatch> out = new ArrayList<>();
        for (PendingTaxReturnRecord item : items) {
            FallbackTaxReturnBatch derived = FallbackTaxReturnBatches.newFallbackTaxReturnBatch(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeFallbackTaxReturnBatch(FallbackTaxReturnBatch item) {
        return PendingTaxReturnRecordPolicies.pendingTaxReturnRecordBucket(item.projectedExposure());
    }
}
