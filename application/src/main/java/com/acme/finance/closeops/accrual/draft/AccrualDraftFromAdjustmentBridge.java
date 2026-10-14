package com.acme.finance.closeops.accrual.draft;

import com.acme.finance.closeops.journal.schedule.AdaptiveJournalAdjustment;
import com.acme.finance.closeops.journal.schedule.AdaptiveJournalAdjustmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AccrualDraftFromAdjustmentBridge {
    private AccrualDraftFromAdjustmentBridge() {}

    public static Map<String, Double> summarizeAdaptiveJournalAdjustmentsForDraft(List<AdaptiveJournalAdjustment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AdaptiveJournalAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<AccrualDraft> deriveAccrualDraftsFromAdjustment(List<AdaptiveJournalAdjustment> items) {
        List<AccrualDraft> out = new ArrayList<>();
        for (AdaptiveJournalAdjustment item : items) {
            AccrualDraft derived = AccrualDrafts.newAccrualDraft(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String computeAccrualDraft(AccrualDraft item) {
        return AdaptiveJournalAdjustmentPolicies.normalizeAdaptiveJournalAdjustmentCode(item.getCode());
    }
}
