package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

import com.acme.finance.closeops.journal.quota.JournalAgreement;
import com.acme.finance.closeops.journal.quota.JournalAgreementPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalConsolidationRollupFromAgreementBridge {
    private GlobalConsolidationRollupFromAgreementBridge() {}

    public static Map<String, Double> summarizeJournalAgreementsForRollup(List<JournalAgreement> items) {
        Map<String, Double> totals = new HashMap<>();
        for (JournalAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalConsolidationRollup> deriveGlobalConsolidationRollupsFromAgreement(List<JournalAgreement> items) {
        List<GlobalConsolidationRollup> out = new ArrayList<>();
        for (JournalAgreement item : items) {
            GlobalConsolidationRollup derived = GlobalConsolidationRollups.newGlobalConsolidationRollup(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileGlobalConsolidationRollup(GlobalConsolidationRollup item) {
        return JournalAgreementPolicies.normalizeJournalAgreementCode(item.getCode());
    }
}
