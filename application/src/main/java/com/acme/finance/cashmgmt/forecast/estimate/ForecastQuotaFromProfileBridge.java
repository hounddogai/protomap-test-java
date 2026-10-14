package com.acme.finance.cashmgmt.forecast.estimate;

import com.acme.finance.cashmgmt.liquidity.liquidityprofile.LenientLiquiditySchedulePolicies;
import com.acme.finance.cashmgmt.liquidity.liquidityprofile.WeightedLiquidityProfile;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ForecastQuotaFromProfileBridge {
    private ForecastQuotaFromProfileBridge() {}

    public static Map<String, Double> summarizeWeightedLiquidityProfilesForQuota(List<WeightedLiquidityProfile> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WeightedLiquidityProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ForecastQuota> deriveForecastQuotasFromProfile(List<WeightedLiquidityProfile> items) {
        List<ForecastQuota> out = new ArrayList<>();
        for (WeightedLiquidityProfile item : items) {
            ForecastQuota derived = ForecastQuotas.newForecastQuota(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double planForecastQuota(ForecastQuota item) {
        return LenientLiquiditySchedulePolicies.lenientLiquidityScheduleWeight(9, true);
    }
}
