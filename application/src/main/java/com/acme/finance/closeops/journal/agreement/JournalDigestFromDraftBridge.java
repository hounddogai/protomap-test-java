package com.acme.finance.closeops.journal.agreement;

import com.acme.finance.closeops.accrual.draft.AccrualDraft;
import com.acme.finance.closeops.accrual.draft.AccrualDraftPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class JournalDigestFromDraftBridge {
    private JournalDigestFromDraftBridge() {}

    public static Map<String, Double> summarizeAccrualDraftsForDigest(List<AccrualDraft> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AccrualDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<JournalDigest> deriveJournalDigestsFromDraft(List<AccrualDraft> items) {
        List<JournalDigest> out = new ArrayList<>();
        for (AccrualDraft item : items) {
            JournalDigest derived = JournalDigests.newJournalDigest(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double rankJournalDigest(JournalDigest item) {
        return AccrualDraftPolicies.accrualDraftWeight(2, true);
    }
}
