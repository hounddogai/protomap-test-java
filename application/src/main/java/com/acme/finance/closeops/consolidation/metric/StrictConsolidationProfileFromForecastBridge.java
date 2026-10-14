package com.acme.finance.closeops.consolidation.metric;

import com.acme.finance.closeops.journal.preference.RegionalJournalForecast;
import com.acme.finance.closeops.journal.preference.RegionalJournalForecastPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictConsolidationProfileFromForecastBridge {
    private StrictConsolidationProfileFromForecastBridge() {}

    public static Map<String, Double> summarizeRegionalJournalForecastsForProfile(List<RegionalJournalForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalJournalForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<StrictConsolidationProfile> deriveStrictConsolidationProfilesFromForecast(List<RegionalJournalForecast> items) {
        List<StrictConsolidationProfile> out = new ArrayList<>();
        for (RegionalJournalForecast item : items) {
            StrictConsolidationProfile derived = StrictConsolidationProfiles.newStrictConsolidationProfile(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planStrictConsolidationProfile(StrictConsolidationProfile item) {
        return RegionalJournalForecastPolicies.regionalJournalForecastBucket(item.netExposure());
    }
}
