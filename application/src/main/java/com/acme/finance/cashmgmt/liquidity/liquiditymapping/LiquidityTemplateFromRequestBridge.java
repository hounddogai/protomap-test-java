package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import com.acme.finance.cashmgmt.liquidity.liquidityrequest.SeasonalLiquidityRequest;
import com.acme.finance.cashmgmt.liquidity.liquidityrequest.SeasonalLiquidityRequestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LiquidityTemplateFromRequestBridge {
    private LiquidityTemplateFromRequestBridge() {}

    public static Map<String, Double> summarizeSeasonalLiquidityRequestsForTemplate(List<SeasonalLiquidityRequest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalLiquidityRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<LiquidityTemplate> deriveLiquidityTemplatesFromRequest(List<SeasonalLiquidityRequest> items) {
        List<LiquidityTemplate> out = new ArrayList<>();
        for (SeasonalLiquidityRequest item : items) {
            LiquidityTemplate derived = LiquidityTemplates.newLiquidityTemplate(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchLiquidityTemplate(LiquidityTemplate item) {
        return SeasonalLiquidityRequestPolicies.seasonalLiquidityRequestBucket(item.netValue());
    }
}
