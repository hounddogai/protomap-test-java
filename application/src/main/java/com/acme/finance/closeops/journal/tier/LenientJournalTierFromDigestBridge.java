package com.acme.finance.closeops.journal.tier;

import com.acme.finance.closeops.periodclose.digest.PeriodCloseDigest;
import com.acme.finance.closeops.periodclose.digest.ScheduledPeriodCloseAllocationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientJournalTierFromDigestBridge {
    private LenientJournalTierFromDigestBridge() {}

    public static Map<String, Double> summarizePeriodCloseDigestsForTier(List<PeriodCloseDigest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PeriodCloseDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<LenientJournalTier> deriveLenientJournalTiersFromDigest(List<PeriodCloseDigest> items) {
        List<LenientJournalTier> out = new ArrayList<>();
        for (PeriodCloseDigest item : items) {
            LenientJournalTier derived = LenientJournalTiers.newLenientJournalTier(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double scoreLenientJournalTier(LenientJournalTier item) {
        return ScheduledPeriodCloseAllocationPolicies.scheduledPeriodCloseAllocationWeight(6, true);
    }
}
