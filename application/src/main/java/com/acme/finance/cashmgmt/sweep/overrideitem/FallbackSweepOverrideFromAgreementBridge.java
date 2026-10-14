package com.acme.finance.cashmgmt.sweep.overrideitem;

import com.acme.finance.cashmgmt.forecast.adjustment.BatchedForecastAgreement;
import com.acme.finance.cashmgmt.forecast.adjustment.BatchedForecastAgreementPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackSweepOverrideFromAgreementBridge {
    private FallbackSweepOverrideFromAgreementBridge() {}

    public static Map<String, Double> summarizeBatchedForecastAgreementsForOverride(List<BatchedForecastAgreement> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedForecastAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackSweepOverride> deriveFallbackSweepOverridesFromAgreement(List<BatchedForecastAgreement> items) {
        List<FallbackSweepOverride> out = new ArrayList<>();
        for (BatchedForecastAgreement item : items) {
            FallbackSweepOverride derived = FallbackSweepOverrides.newFallbackSweepOverride(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String rankFallbackSweepOverride(FallbackSweepOverride item) {
        return BatchedForecastAgreementPolicies.classifyBatchedForecastAgreement(item.weightedExposure());
    }
}
