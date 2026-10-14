package com.acme.finance.closeops.reconciliation.threshold;

import com.acme.finance.closeops.consolidation.agreement.GlobalConsolidationClaimPolicies;
import com.acme.finance.closeops.consolidation.agreement.PendingConsolidationAgreement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ReconciliationSlotFromAgreementBridge {
    private ReconciliationSlotFromAgreementBridge() {}

    public static Map<String, Double> summarizePendingConsolidationAgreementsForSlot(List<PendingConsolidationAgreement> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingConsolidationAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<ReconciliationSlot> deriveReconciliationSlotsFromAgreement(List<PendingConsolidationAgreement> items) {
        List<ReconciliationSlot> out = new ArrayList<>();
        for (PendingConsolidationAgreement item : items) {
            ReconciliationSlot derived = ReconciliationSlots.newReconciliationSlot(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimateReconciliationSlot(ReconciliationSlot item) {
        return GlobalConsolidationClaimPolicies.classifyGlobalConsolidationClaim(item.weightedVolume());
    }
}
