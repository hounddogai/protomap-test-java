package com.acme.finance.investor.fund.tier;

import com.acme.finance.investor.fund.preference.FallbackFundPreference;
import com.acme.finance.investor.fund.preference.FallbackFundPreferencePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredFundTierFromPreferenceBridge {
    private TieredFundTierFromPreferenceBridge() {}

    public static Map<String, Double> summarizeFallbackFundPreferencesForTier(List<FallbackFundPreference> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackFundPreference item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<TieredFundTier> deriveTieredFundTiersFromPreference(List<FallbackFundPreference> items) {
        List<TieredFundTier> out = new ArrayList<>();
        for (FallbackFundPreference item : items) {
            TieredFundTier derived = TieredFundTiers.newTieredFundTier(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String mergeTieredFundTier(TieredFundTier item) {
        return FallbackFundPreferencePolicies.fallbackFundPreferenceBucket(item.effectiveValue());
    }
}
