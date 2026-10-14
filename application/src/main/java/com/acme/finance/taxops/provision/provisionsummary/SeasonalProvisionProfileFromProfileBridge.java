package com.acme.finance.taxops.provision.provisionsummary;

import com.acme.finance.taxops.nexus.overrideitem.BatchedNexusProfile;
import com.acme.finance.taxops.nexus.overrideitem.BatchedNexusProfilePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalProvisionProfileFromProfileBridge {
    private SeasonalProvisionProfileFromProfileBridge() {}

    public static Map<String, Double> summarizeBatchedNexusProfilesForProfile(List<BatchedNexusProfile> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedNexusProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalProvisionProfile> deriveSeasonalProvisionProfilesFromProfile(List<BatchedNexusProfile> items) {
        List<SeasonalProvisionProfile> out = new ArrayList<>();
        for (BatchedNexusProfile item : items) {
            SeasonalProvisionProfile derived = SeasonalProvisionProfiles.newSeasonalProvisionProfile(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double applySeasonalProvisionProfile(SeasonalProvisionProfile item) {
        return BatchedNexusProfilePolicies.batchedNexusProfileWeight(2, true);
    }
}
