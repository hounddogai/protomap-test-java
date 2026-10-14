package com.acme.finance.cashmgmt.liquidity.liquidityrequest;

import com.acme.finance.cashmgmt.liquidity.tier.LiquidityReviewPolicies;
import com.acme.finance.cashmgmt.liquidity.tier.LiquidityTier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalLiquidityRequestFromTierBridge {
    private SeasonalLiquidityRequestFromTierBridge() {}

    public static Map<String, Double> summarizeLiquidityTiersForRequest(List<LiquidityTier> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LiquidityTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalLiquidityRequest> deriveSeasonalLiquidityRequestsFromTier(List<LiquidityTier> items) {
        List<SeasonalLiquidityRequest> out = new ArrayList<>();
        for (LiquidityTier item : items) {
            SeasonalLiquidityRequest derived = SeasonalLiquidityRequests.newSeasonalLiquidityRequest(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double matchSeasonalLiquidityRequest(SeasonalLiquidityRequest item) {
        return LiquidityReviewPolicies.liquidityReviewWeight(9, true);
    }
}
