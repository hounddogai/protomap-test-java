package com.acme.finance.regreport.statutoryreturn.returngroup;

import com.acme.finance.regreport.attestation.tier.AttestationTier;
import com.acme.finance.regreport.attestation.tier.PendingAttestationMilestonePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalStatutoryReturnGroupFromTierBridge {
    private SeasonalStatutoryReturnGroupFromTierBridge() {}

    public static Map<String, Double> summarizeAttestationTiersForGroup(List<AttestationTier> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AttestationTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalStatutoryReturnGroup> deriveSeasonalStatutoryReturnGroupsFromTier(List<AttestationTier> items) {
        List<SeasonalStatutoryReturnGroup> out = new ArrayList<>();
        for (AttestationTier item : items) {
            SeasonalStatutoryReturnGroup derived = SeasonalStatutoryReturnGroups.newSeasonalStatutoryReturnGroup(
                    item.getCode() + "-next",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeSeasonalStatutoryReturnGroup(SeasonalStatutoryReturnGroup item) {
        return PendingAttestationMilestonePolicies.pendingAttestationMilestoneBucket(item.adjustedVolume());
    }
}
