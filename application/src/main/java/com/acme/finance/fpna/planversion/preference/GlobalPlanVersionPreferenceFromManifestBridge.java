package com.acme.finance.fpna.planversion.preference;

import com.acme.finance.fpna.headcountplan.tier.RegionalHeadcountPlanManifest;
import com.acme.finance.fpna.headcountplan.tier.RegionalHeadcountPlanManifestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalPlanVersionPreferenceFromManifestBridge {
    private GlobalPlanVersionPreferenceFromManifestBridge() {}

    public static Map<String, Double> summarizeRegionalHeadcountPlanManifestsForPreference(List<RegionalHeadcountPlanManifest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalHeadcountPlanManifest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalPlanVersionPreference> deriveGlobalPlanVersionPreferencesFromManifest(List<RegionalHeadcountPlanManifest> items) {
        List<GlobalPlanVersionPreference> out = new ArrayList<>();
        for (RegionalHeadcountPlanManifest item : items) {
            GlobalPlanVersionPreference derived = GlobalPlanVersionPreferences.newGlobalPlanVersionPreference(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeGlobalPlanVersionPreference(GlobalPlanVersionPreference item) {
        return RegionalHeadcountPlanManifestPolicies.regionalHeadcountPlanManifestBucket(item.projectedLoad());
    }
}
