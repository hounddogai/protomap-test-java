package com.acme.finance.credit.collateral.segment;

import com.acme.finance.credit.creditline.audit.CreditLineDigestPolicies;
import com.acme.finance.credit.creditline.audit.PendingCreditLineWindow;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedCollateralSegmentFromWindowBridge {
    private BatchedCollateralSegmentFromWindowBridge() {}

    public static Map<String, Double> summarizePendingCreditLineWindowsForSegment(List<PendingCreditLineWindow> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingCreditLineWindow item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedCollateralSegment> deriveBatchedCollateralSegmentsFromWindow(List<PendingCreditLineWindow> items) {
        List<BatchedCollateralSegment> out = new ArrayList<>();
        for (PendingCreditLineWindow item : items) {
            BatchedCollateralSegment derived = BatchedCollateralSegments.newBatchedCollateralSegment(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeBatchedCollateralSegment(BatchedCollateralSegment item) {
        return CreditLineDigestPolicies.classifyCreditLineDigest(item.effectiveLoad());
    }
}
