package com.acme.finance.closeops.journal.mapping;

import com.acme.finance.closeops.periodclose.claim.PeriodCloseAllocationPolicies;
import com.acme.finance.closeops.periodclose.claim.PeriodCloseClaim;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class JournalBundleFromClaimBridge {
    private JournalBundleFromClaimBridge() {}

    public static Map<String, Double> summarizePeriodCloseClaimsForBundle(List<PeriodCloseClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PeriodCloseClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<JournalBundle> deriveJournalBundlesFromClaim(List<PeriodCloseClaim> items) {
        List<JournalBundle> out = new ArrayList<>();
        for (PeriodCloseClaim item : items) {
            JournalBundle derived = JournalBundles.newJournalBundle(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String deriveJournalBundle(JournalBundle item) {
        return PeriodCloseAllocationPolicies.periodCloseAllocationBucket(item.projectedVolume());
    }
}
