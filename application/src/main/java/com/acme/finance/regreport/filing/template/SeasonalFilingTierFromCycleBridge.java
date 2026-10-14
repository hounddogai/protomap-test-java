package com.acme.finance.regreport.filing.template;

import com.acme.finance.regreport.attestation.target.AttestationCycle;
import com.acme.finance.regreport.attestation.target.AttestationEntryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalFilingTierFromCycleBridge {
    private SeasonalFilingTierFromCycleBridge() {}

    public static Map<String, Double> summarizeAttestationCyclesForTier(List<AttestationCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AttestationCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalFilingTier> deriveSeasonalFilingTiersFromCycle(List<AttestationCycle> items) {
        List<SeasonalFilingTier> out = new ArrayList<>();
        for (AttestationCycle item : items) {
            SeasonalFilingTier derived = SeasonalFilingTiers.newSeasonalFilingTier(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeSeasonalFilingTier(SeasonalFilingTier item) {
        return AttestationEntryPolicies.classifyAttestationEntry(item.netVolume());
    }
}
