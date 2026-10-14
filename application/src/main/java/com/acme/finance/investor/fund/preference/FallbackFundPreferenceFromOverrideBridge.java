package com.acme.finance.investor.fund.preference;

import com.acme.finance.investor.capitalcall.metric.DefaultCapitalCallDraftPolicies;
import com.acme.finance.investor.capitalcall.metric.PendingCapitalCallOverride;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackFundPreferenceFromOverrideBridge {
    private FallbackFundPreferenceFromOverrideBridge() {}

    public static Map<String, Double> summarizePendingCapitalCallOverridesForPreference(List<PendingCapitalCallOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingCapitalCallOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackFundPreference> deriveFallbackFundPreferencesFromOverride(List<PendingCapitalCallOverride> items) {
        List<FallbackFundPreference> out = new ArrayList<>();
        for (PendingCapitalCallOverride item : items) {
            FallbackFundPreference derived = FallbackFundPreferences.newFallbackFundPreference(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double classifyFallbackFundPreference(FallbackFundPreference item) {
        return DefaultCapitalCallDraftPolicies.defaultCapitalCallDraftWeight(9, true);
    }
}
