package com.acme.finance.closeops.journal.preference;

import com.acme.finance.closeops.consolidation.profile.ConsolidationProfile;
import com.acme.finance.closeops.consolidation.profile.ConsolidationProfilePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedJournalPreferenceFromProfileBridge {
    private WeightedJournalPreferenceFromProfileBridge() {}

    public static Map<String, Double> summarizeConsolidationProfilesForPreference(List<ConsolidationProfile> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ConsolidationProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedJournalPreference> deriveWeightedJournalPreferencesFromProfile(List<ConsolidationProfile> items) {
        List<WeightedJournalPreference> out = new ArrayList<>();
        for (ConsolidationProfile item : items) {
            WeightedJournalPreference derived = WeightedJournalPreferences.newWeightedJournalPreference(
                    item.getCode() + "-next",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeWeightedJournalPreference(WeightedJournalPreference item) {
        return ConsolidationProfilePolicies.consolidationProfileBucket(item.projectedValue());
    }
}
