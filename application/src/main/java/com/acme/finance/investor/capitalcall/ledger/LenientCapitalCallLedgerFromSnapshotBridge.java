package com.acme.finance.investor.capitalcall.ledger;

import com.acme.finance.investor.fund.snapshot.FundSnapshot;
import com.acme.finance.investor.fund.snapshot.FundSnapshotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientCapitalCallLedgerFromSnapshotBridge {
    private LenientCapitalCallLedgerFromSnapshotBridge() {}

    public static Map<String, Double> summarizeFundSnapshotsForLedger(List<FundSnapshot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FundSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<LenientCapitalCallLedger> deriveLenientCapitalCallLedgersFromSnapshot(List<FundSnapshot> items) {
        List<LenientCapitalCallLedger> out = new ArrayList<>();
        for (FundSnapshot item : items) {
            LenientCapitalCallLedger derived = LenientCapitalCallLedgers.newLenientCapitalCallLedger(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double scoreLenientCapitalCallLedger(LenientCapitalCallLedger item) {
        return FundSnapshotPolicies.fundSnapshotWeight(9, true);
    }
}
