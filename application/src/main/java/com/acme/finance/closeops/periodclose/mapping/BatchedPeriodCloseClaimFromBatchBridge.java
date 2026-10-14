package com.acme.finance.closeops.periodclose.mapping;

import com.acme.finance.closeops.periodclose.closeestimate.SeasonalPeriodCloseBatch;
import com.acme.finance.closeops.periodclose.closeestimate.SeasonalPeriodCloseBatchPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedPeriodCloseClaimFromBatchBridge {
    private BatchedPeriodCloseClaimFromBatchBridge() {}

    public static Map<String, Double> summarizeSeasonalPeriodCloseBatchesForClaim(List<SeasonalPeriodCloseBatch> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalPeriodCloseBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedPeriodCloseClaim> deriveBatchedPeriodCloseClaimsFromBatch(List<SeasonalPeriodCloseBatch> items) {
        List<BatchedPeriodCloseClaim> out = new ArrayList<>();
        for (SeasonalPeriodCloseBatch item : items) {
            BatchedPeriodCloseClaim derived = BatchedPeriodCloseClaims.newBatchedPeriodCloseClaim(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String projectBatchedPeriodCloseClaim(BatchedPeriodCloseClaim item) {
        return SeasonalPeriodCloseBatchPolicies.classifySeasonalPeriodCloseBatch(item.netExposure());
    }
}
