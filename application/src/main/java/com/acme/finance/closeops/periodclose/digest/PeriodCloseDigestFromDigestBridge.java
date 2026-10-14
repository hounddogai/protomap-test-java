package com.acme.finance.closeops.periodclose.digest;

import com.acme.finance.closeops.journal.target.PendingJournalDigest;
import com.acme.finance.closeops.journal.target.PendingJournalDigestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PeriodCloseDigestFromDigestBridge {
    private PeriodCloseDigestFromDigestBridge() {}

    public static Map<String, Double> summarizePendingJournalDigestsForDigest(List<PendingJournalDigest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingJournalDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<PeriodCloseDigest> derivePeriodCloseDigestsFromDigest(List<PendingJournalDigest> items) {
        List<PeriodCloseDigest> out = new ArrayList<>();
        for (PendingJournalDigest item : items) {
            PeriodCloseDigest derived = PeriodCloseDigests.newPeriodCloseDigest(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String applyPeriodCloseDigest(PeriodCloseDigest item) {
        return PendingJournalDigestPolicies.pendingJournalDigestBucket(item.netLoad());
    }
}
