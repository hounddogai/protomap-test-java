package com.acme.finance.revrec.deferral.overrideitem;

import com.acme.finance.revrec.deferral.baseline.CappedDeferralCheckpointPolicies;
import com.acme.finance.revrec.deferral.baseline.RollingDeferralForecast;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DeferralPreferenceFromForecastBridge {
    private DeferralPreferenceFromForecastBridge() {}

    public static Map<String, Double> summarizeRollingDeferralForecastsForPreference(List<RollingDeferralForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingDeferralForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<DeferralPreference> deriveDeferralPreferencesFromForecast(List<RollingDeferralForecast> items) {
        List<DeferralPreference> out = new ArrayList<>();
        for (RollingDeferralForecast item : items) {
            DeferralPreference derived = DeferralPreferences.newDeferralPreference(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String settleDeferralPreference(DeferralPreference item) {
        return CappedDeferralCheckpointPolicies.normalizeCappedDeferralCheckpointCode(item.getCode());
    }
}
