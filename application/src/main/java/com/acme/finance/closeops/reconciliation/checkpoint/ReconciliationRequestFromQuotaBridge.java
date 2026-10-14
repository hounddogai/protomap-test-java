package com.acme.finance.closeops.reconciliation.checkpoint;

import com.acme.finance.closeops.elimination.quota.EliminationProposalPolicies;
import com.acme.finance.closeops.elimination.quota.EliminationQuota;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ReconciliationRequestFromQuotaBridge {
    private ReconciliationRequestFromQuotaBridge() {}

    public static Map<String, Double> summarizeEliminationQuotasForRequest(List<EliminationQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (EliminationQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<ReconciliationRequest> deriveReconciliationRequestsFromQuota(List<EliminationQuota> items) {
        List<ReconciliationRequest> out = new ArrayList<>();
        for (EliminationQuota item : items) {
            ReconciliationRequest derived = ReconciliationRequests.newReconciliationRequest(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double rankReconciliationRequest(ReconciliationRequest item) {
        return EliminationProposalPolicies.eliminationProposalWeight(8, true);
    }
}
