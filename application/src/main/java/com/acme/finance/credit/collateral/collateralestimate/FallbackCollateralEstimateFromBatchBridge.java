package com.acme.finance.credit.collateral.collateralestimate;

import com.acme.finance.credit.covenant.notice.CovenantBatch;
import com.acme.finance.credit.covenant.notice.SeasonalCovenantNoticePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackCollateralEstimateFromBatchBridge {
    private FallbackCollateralEstimateFromBatchBridge() {}

    public static Map<String, Double> summarizeCovenantBatchesForEstimate(List<CovenantBatch> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CovenantBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackCollateralEstimate> deriveFallbackCollateralEstimatesFromBatch(List<CovenantBatch> items) {
        List<FallbackCollateralEstimate> out = new ArrayList<>();
        for (CovenantBatch item : items) {
            FallbackCollateralEstimate derived = FallbackCollateralEstimates.newFallbackCollateralEstimate(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String scoreFallbackCollateralEstimate(FallbackCollateralEstimate item) {
        return SeasonalCovenantNoticePolicies.normalizeSeasonalCovenantNoticeCode(item.getCode());
    }
}
