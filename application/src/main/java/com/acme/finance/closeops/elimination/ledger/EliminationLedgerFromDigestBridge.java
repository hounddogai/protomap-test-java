package com.acme.finance.closeops.elimination.ledger;

import com.acme.finance.closeops.elimination.quota.EliminationDigest;
import com.acme.finance.closeops.elimination.quota.EliminationRulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class EliminationLedgerFromDigestBridge {
    private EliminationLedgerFromDigestBridge() {}

    public static Map<String, Double> summarizeEliminationDigestsForLedger(List<EliminationDigest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (EliminationDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<EliminationLedger> deriveEliminationLedgersFromDigest(List<EliminationDigest> items) {
        List<EliminationLedger> out = new ArrayList<>();
        for (EliminationDigest item : items) {
            EliminationLedger derived = EliminationLedgers.newEliminationLedger(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String deriveEliminationLedger(EliminationLedger item) {
        return EliminationRulePolicies.normalizeEliminationRuleCode(item.getCode());
    }
}
