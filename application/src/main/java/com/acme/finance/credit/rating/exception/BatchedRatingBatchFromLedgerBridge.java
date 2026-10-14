package com.acme.finance.credit.rating.exception;

import com.acme.finance.credit.creditline.segment.CreditLineLedger;
import com.acme.finance.credit.creditline.segment.CreditLineLedgerPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedRatingBatchFromLedgerBridge {
    private BatchedRatingBatchFromLedgerBridge() {}

    public static Map<String, Double> summarizeCreditLineLedgersForBatch(List<CreditLineLedger> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CreditLineLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedRatingBatch> deriveBatchedRatingBatchesFromLedger(List<CreditLineLedger> items) {
        List<BatchedRatingBatch> out = new ArrayList<>();
        for (CreditLineLedger item : items) {
            BatchedRatingBatch derived = BatchedRatingBatches.newBatchedRatingBatch(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeBatchedRatingBatch(BatchedRatingBatch item) {
        return CreditLineLedgerPolicies.classifyCreditLineLedger(item.weightedValue());
    }
}
