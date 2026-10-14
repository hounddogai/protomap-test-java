package com.acme.finance.cashmgmt.liquidity.tier;

import com.acme.finance.cashmgmt.forecast.audit.AdaptiveForecastAdjustmentPolicies;
import com.acme.finance.cashmgmt.forecast.audit.ManualForecastDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingLiquidityAgreementFromDigestBridge {
    private PendingLiquidityAgreementFromDigestBridge() {}

    public static Map<String, Double> summarizeManualForecastDigestsForAgreement(List<ManualForecastDigest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualForecastDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<PendingLiquidityAgreement> derivePendingLiquidityAgreementsFromDigest(List<ManualForecastDigest> items) {
        List<PendingLiquidityAgreement> out = new ArrayList<>();
        for (ManualForecastDigest item : items) {
            PendingLiquidityAgreement derived = PendingLiquidityAgreements.newPendingLiquidityAgreement(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String settlePendingLiquidityAgreement(PendingLiquidityAgreement item) {
        return AdaptiveForecastAdjustmentPolicies.adaptiveForecastAdjustmentBucket(item.projectedExposure());
    }
}
