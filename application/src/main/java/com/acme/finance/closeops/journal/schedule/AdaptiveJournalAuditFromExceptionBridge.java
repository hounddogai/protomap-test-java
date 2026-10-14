package com.acme.finance.closeops.journal.schedule;

import com.acme.finance.closeops.elimination.eliminationpolicy.EliminationAuditPolicies;
import com.acme.finance.closeops.elimination.eliminationpolicy.FallbackEliminationException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptiveJournalAuditFromExceptionBridge {
    private AdaptiveJournalAuditFromExceptionBridge() {}

    public static Map<String, Double> summarizeFallbackEliminationExceptionsForAudit(List<FallbackEliminationException> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackEliminationException item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptiveJournalAudit> deriveAdaptiveJournalAuditsFromException(List<FallbackEliminationException> items) {
        List<AdaptiveJournalAudit> out = new ArrayList<>();
        for (FallbackEliminationException item : items) {
            AdaptiveJournalAudit derived = AdaptiveJournalAudits.newAdaptiveJournalAudit(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String rankAdaptiveJournalAudit(AdaptiveJournalAudit item) {
        return EliminationAuditPolicies.normalizeEliminationAuditCode(item.getCode());
    }
}
