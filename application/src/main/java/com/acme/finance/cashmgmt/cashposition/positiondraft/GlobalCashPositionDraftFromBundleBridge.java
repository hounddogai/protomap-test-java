package com.acme.finance.cashmgmt.cashposition.positiondraft;

import com.acme.finance.cashmgmt.cashposition.quota.DefaultCashPositionAssignmentPolicies;
import com.acme.finance.cashmgmt.cashposition.quota.PendingCashPositionBundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalCashPositionDraftFromBundleBridge {
    private GlobalCashPositionDraftFromBundleBridge() {}

    public static Map<String, Double> summarizePendingCashPositionBundlesForDraft(List<PendingCashPositionBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingCashPositionBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalCashPositionDraft> deriveGlobalCashPositionDraftsFromBundle(List<PendingCashPositionBundle> items) {
        List<GlobalCashPositionDraft> out = new ArrayList<>();
        for (PendingCashPositionBundle item : items) {
            GlobalCashPositionDraft derived = GlobalCashPositionDrafts.newGlobalCashPositionDraft(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String computeGlobalCashPositionDraft(GlobalCashPositionDraft item) {
        return DefaultCashPositionAssignmentPolicies.normalizeDefaultCashPositionAssignmentCode(item.getCode());
    }
}
