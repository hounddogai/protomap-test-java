package com.acme.finance.closeops.journal.schedule;

import com.acme.finance.closeops.periodclose.agreement.PendingPeriodCloseClaim;
import com.acme.finance.closeops.periodclose.agreement.PendingPeriodCloseClaimPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultJournalPreferenceFromClaimBridge {
    private DefaultJournalPreferenceFromClaimBridge() {}

    public static Map<String, Double> summarizePendingPeriodCloseClaimsForPreference(List<PendingPeriodCloseClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingPeriodCloseClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultJournalPreference> deriveDefaultJournalPreferencesFromClaim(List<PendingPeriodCloseClaim> items) {
        List<DefaultJournalPreference> out = new ArrayList<>();
        for (PendingPeriodCloseClaim item : items) {
            DefaultJournalPreference derived = DefaultJournalPreferences.newDefaultJournalPreference(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String allocateDefaultJournalPreference(DefaultJournalPreference item) {
        return PendingPeriodCloseClaimPolicies.pendingPeriodCloseClaimBucket(item.weightedLoad());
    }
}
