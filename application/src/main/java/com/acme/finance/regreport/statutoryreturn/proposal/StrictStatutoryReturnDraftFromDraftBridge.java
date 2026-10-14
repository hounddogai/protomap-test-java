package com.acme.finance.regreport.statutoryreturn.proposal;

import com.acme.finance.regreport.statutoryreturn.draft.StatutoryReturnDraft;
import com.acme.finance.regreport.statutoryreturn.draft.StatutoryReturnDraftPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictStatutoryReturnDraftFromDraftBridge {
    private StrictStatutoryReturnDraftFromDraftBridge() {}

    public static Map<String, Double> summarizeStatutoryReturnDraftsForDraft(List<StatutoryReturnDraft> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StatutoryReturnDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<StrictStatutoryReturnDraft> deriveStrictStatutoryReturnDraftsFromDraft(List<StatutoryReturnDraft> items) {
        List<StrictStatutoryReturnDraft> out = new ArrayList<>();
        for (StatutoryReturnDraft item : items) {
            StrictStatutoryReturnDraft derived = StrictStatutoryReturnDrafts.newStrictStatutoryReturnDraft(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String mergeStrictStatutoryReturnDraft(StrictStatutoryReturnDraft item) {
        return StatutoryReturnDraftPolicies.normalizeStatutoryReturnDraftCode(item.getCode());
    }
}
