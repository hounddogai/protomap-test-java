package com.acme.finance.closeops.accrual.score;

import com.acme.finance.closeops.elimination.audit.LenientEliminationAudit;
import com.acme.finance.closeops.elimination.audit.LenientEliminationAuditPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictAccrualDraftFromAuditBridge {
    private StrictAccrualDraftFromAuditBridge() {}

    public static Map<String, Double> summarizeLenientEliminationAuditsForDraft(List<LenientEliminationAudit> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LenientEliminationAudit item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<StrictAccrualDraft> deriveStrictAccrualDraftsFromAudit(List<LenientEliminationAudit> items) {
        List<StrictAccrualDraft> out = new ArrayList<>();
        for (LenientEliminationAudit item : items) {
            StrictAccrualDraft derived = StrictAccrualDrafts.newStrictAccrualDraft(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balanceStrictAccrualDraft(StrictAccrualDraft item) {
        return LenientEliminationAuditPolicies.normalizeLenientEliminationAuditCode(item.getCode());
    }
}
