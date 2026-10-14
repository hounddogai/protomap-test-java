package com.acme.finance.cashmgmt.cashposition.draft;

import com.acme.finance.cashmgmt.bankstatement.snapshot.BankStatementAllocationPolicies;
import com.acme.finance.cashmgmt.bankstatement.snapshot.BankStatementSnapshot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientCashPositionScoreFromSnapshotBridge {
    private LenientCashPositionScoreFromSnapshotBridge() {}

    public static Map<String, Double> summarizeBankStatementSnapshotsForScore(List<BankStatementSnapshot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BankStatementSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<LenientCashPositionScore> deriveLenientCashPositionScoresFromSnapshot(List<BankStatementSnapshot> items) {
        List<LenientCashPositionScore> out = new ArrayList<>();
        for (BankStatementSnapshot item : items) {
            LenientCashPositionScore derived = LenientCashPositionScores.newLenientCashPositionScore(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyLenientCashPositionScoreExtra(LenientCashPositionScore item) {
        return BankStatementAllocationPolicies.classifyBankStatementAllocation(item.netLoad());
    }
}
