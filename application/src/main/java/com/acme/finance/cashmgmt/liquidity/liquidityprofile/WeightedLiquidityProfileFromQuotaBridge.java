package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

import com.acme.finance.cashmgmt.cashposition.quota.CashPositionQuota;
import com.acme.finance.cashmgmt.cashposition.quota.CashPositionQuotaPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedLiquidityProfileFromQuotaBridge {
    private WeightedLiquidityProfileFromQuotaBridge() {}

    public static Map<String, Double> summarizeCashPositionQuotasForProfile(List<CashPositionQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CashPositionQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedLiquidityProfile> deriveWeightedLiquidityProfilesFromQuota(List<CashPositionQuota> items) {
        List<WeightedLiquidityProfile> out = new ArrayList<>();
        for (CashPositionQuota item : items) {
            WeightedLiquidityProfile derived = WeightedLiquidityProfiles.newWeightedLiquidityProfile(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeWeightedLiquidityProfile(WeightedLiquidityProfile item) {
        return CashPositionQuotaPolicies.cashPositionQuotaBucket(item.projectedVolume());
    }
}
