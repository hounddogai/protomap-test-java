package com.acme.finance.closeops.accrual.accrualassignment;

import com.acme.finance.closeops.journal.target.JournalTargetPolicies;
import com.acme.finance.closeops.journal.target.SeasonalJournalDraft;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualAccrualDigestFromDraftBridge {
    private ManualAccrualDigestFromDraftBridge() {}

    public static Map<String, Double> summarizeSeasonalJournalDraftsForDigest(List<SeasonalJournalDraft> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalJournalDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<ManualAccrualDigest> deriveManualAccrualDigestsFromDraft(List<SeasonalJournalDraft> items) {
        List<ManualAccrualDigest> out = new ArrayList<>();
        for (SeasonalJournalDraft item : items) {
            ManualAccrualDigest derived = ManualAccrualDigests.newManualAccrualDigest(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String applyManualAccrualDigest(ManualAccrualDigest item) {
        return JournalTargetPolicies.classifyJournalTarget(item.projectedVolume());
    }
}
