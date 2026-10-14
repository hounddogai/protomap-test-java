package com.acme.finance.closeops.accrual.ledger;

import com.acme.finance.closeops.journal.journalpolicy.JournalRollup;
import com.acme.finance.closeops.journal.journalpolicy.WeightedJournalPolicyPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AccrualLedgerFromRollupBridge {
    private AccrualLedgerFromRollupBridge() {}

    public static Map<String, Double> summarizeJournalRollupsForLedger(List<JournalRollup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (JournalRollup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<AccrualLedger> deriveAccrualLedgersFromRollup(List<JournalRollup> items) {
        List<AccrualLedger> out = new ArrayList<>();
        for (JournalRollup item : items) {
            AccrualLedger derived = AccrualLedgers.newAccrualLedger(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchAccrualLedger(AccrualLedger item) {
        return WeightedJournalPolicyPolicies.normalizeWeightedJournalPolicyCode(item.getCode());
    }
}
