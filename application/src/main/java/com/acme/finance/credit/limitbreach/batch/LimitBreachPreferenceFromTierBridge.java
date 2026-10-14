package com.acme.finance.credit.limitbreach.batch;

import com.acme.finance.credit.limitbreach.tieredbreachsnapshot.LimitBreachTier;
import com.acme.finance.credit.limitbreach.tieredbreachsnapshot.PrimaryLimitBreachSnapshotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LimitBreachPreferenceFromTierBridge {
    private LimitBreachPreferenceFromTierBridge() {}

    public static Map<String, Double> summarizeLimitBreachTiersForPreference(List<LimitBreachTier> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LimitBreachTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<LimitBreachPreference> deriveLimitBreachPreferencesFromTier(List<LimitBreachTier> items) {
        List<LimitBreachPreference> out = new ArrayList<>();
        for (LimitBreachTier item : items) {
            LimitBreachPreference derived = LimitBreachPreferences.newLimitBreachPreference(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeLimitBreachPreference(LimitBreachPreference item) {
        return PrimaryLimitBreachSnapshotPolicies.primaryLimitBreachSnapshotBucket(item.weightedValue());
    }
}
