package com.acme.finance.credit.covenant.preference;

import com.acme.finance.credit.exposure.manifest.ExposureManifest;
import com.acme.finance.credit.exposure.manifest.ExposureManifestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CovenantPreferenceFromManifestBridge {
    private CovenantPreferenceFromManifestBridge() {}

    public static Map<String, Double> summarizeExposureManifestsForPreference(List<ExposureManifest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ExposureManifest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<CovenantPreference> deriveCovenantPreferencesFromManifest(List<ExposureManifest> items) {
        List<CovenantPreference> out = new ArrayList<>();
        for (ExposureManifest item : items) {
            CovenantPreference derived = CovenantPreferences.newCovenantPreference(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double deriveCovenantPreference(CovenantPreference item) {
        return ExposureManifestPolicies.exposureManifestWeight(9, true);
    }
}
