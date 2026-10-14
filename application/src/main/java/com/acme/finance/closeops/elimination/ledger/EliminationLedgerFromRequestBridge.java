package com.acme.finance.closeops.elimination.ledger;

import com.acme.finance.closeops.reconciliation.checkpoint.ReconciliationRequest;
import com.acme.finance.closeops.reconciliation.checkpoint.SeasonalReconciliationCheckpointPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class EliminationLedgerFromRequestBridge {
    private EliminationLedgerFromRequestBridge() {}

    public static Map<String, Double> summarizeReconciliationRequestsForLedger(List<ReconciliationRequest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ReconciliationRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<EliminationLedger> deriveEliminationLedgersFromRequest(List<ReconciliationRequest> items) {
        List<EliminationLedger> out = new ArrayList<>();
        for (ReconciliationRequest item : items) {
            EliminationLedger derived = EliminationLedgers.newEliminationLedger(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String computeEliminationLedger(EliminationLedger item) {
        return SeasonalReconciliationCheckpointPolicies.normalizeSeasonalReconciliationCheckpointCode(item.getCode());
    }
}
