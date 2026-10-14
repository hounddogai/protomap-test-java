package com.acme.finance.closeops.elimination.eliminationledger;

import com.acme.finance.closeops.elimination.ledger.EliminationBatch;
import com.acme.finance.closeops.elimination.ledger.EliminationLedgerPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualEliminationRollupFromBatchBridge {
    private ManualEliminationRollupFromBatchBridge() {}

    public static Map<String, Double> summarizeEliminationBatchesForRollup(List<EliminationBatch> items) {
        Map<String, Double> totals = new HashMap<>();
        for (EliminationBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ManualEliminationRollup> deriveManualEliminationRollupsFromBatch(List<EliminationBatch> items) {
        List<ManualEliminationRollup> out = new ArrayList<>();
        for (EliminationBatch item : items) {
            ManualEliminationRollup derived = ManualEliminationRollups.newManualEliminationRollup(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planManualEliminationRollup(ManualEliminationRollup item) {
        return EliminationLedgerPolicies.normalizeEliminationLedgerCode(item.getCode());
    }
}
