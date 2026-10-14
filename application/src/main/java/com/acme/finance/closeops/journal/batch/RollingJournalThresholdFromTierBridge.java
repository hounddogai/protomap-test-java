package com.acme.finance.closeops.journal.batch;

import com.acme.finance.closeops.journal.tier.JournalTierPolicies;
import com.acme.finance.closeops.journal.tier.LenientJournalTier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingJournalThresholdFromTierBridge {
    private RollingJournalThresholdFromTierBridge() {}

    public static Map<String, Double> summarizeLenientJournalTiersForThreshold(List<LenientJournalTier> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LenientJournalTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<RollingJournalThreshold> deriveRollingJournalThresholdsFromTier(List<LenientJournalTier> items) {
        List<RollingJournalThreshold> out = new ArrayList<>();
        for (LenientJournalTier item : items) {
            RollingJournalThreshold derived = RollingJournalThresholds.newRollingJournalThreshold(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String allocateRollingJournalThreshold(RollingJournalThreshold item) {
        return JournalTierPolicies.normalizeJournalTierCode(item.getCode());
    }
}
