package com.acme.finance.cashmgmt.liquidity.overrideitem;

import com.acme.finance.cashmgmt.forecast.forecastaudit.AdaptiveForecastRule;
import com.acme.finance.cashmgmt.forecast.forecastaudit.PrimaryForecastReviewPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedLiquidityRollupFromRuleBridge {
    private CappedLiquidityRollupFromRuleBridge() {}

    public static Map<String, Double> summarizeAdaptiveForecastRulesForRollup(List<AdaptiveForecastRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AdaptiveForecastRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<CappedLiquidityRollup> deriveCappedLiquidityRollupsFromRule(List<AdaptiveForecastRule> items) {
        List<CappedLiquidityRollup> out = new ArrayList<>();
        for (AdaptiveForecastRule item : items) {
            CappedLiquidityRollup derived = CappedLiquidityRollups.newCappedLiquidityRollup(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balanceCappedLiquidityRollup(CappedLiquidityRollup item) {
        return PrimaryForecastReviewPolicies.normalizePrimaryForecastReviewCode(item.getCode());
    }
}
