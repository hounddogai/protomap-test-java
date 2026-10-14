package com.acme.finance.closeops.elimination.eliminationpolicy;

import com.acme.finance.closeops.journal.quota.JournalAgreement;
import com.acme.finance.closeops.journal.quota.JournalQuotaPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class EliminationAuditFromAgreementBridge {
    private EliminationAuditFromAgreementBridge() {}

    public static Map<String, Double> summarizeJournalAgreementsForAudit(List<JournalAgreement> items) {
        Map<String, Double> totals = new HashMap<>();
        for (JournalAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<EliminationAudit> deriveEliminationAuditsFromAgreement(List<JournalAgreement> items) {
        List<EliminationAudit> out = new ArrayList<>();
        for (JournalAgreement item : items) {
            EliminationAudit derived = EliminationAudits.newEliminationAudit(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String projectEliminationAudit(EliminationAudit item) {
        return JournalQuotaPolicies.normalizeJournalQuotaCode(item.getCode());
    }
}
