package com.acme.finance.cashmgmt.bankstatement.overrideitem;

import com.acme.finance.cashmgmt.sweep.slot.DefaultSweepSlotPolicies;
import com.acme.finance.cashmgmt.sweep.slot.SweepVariance;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BankStatementBaselineFromVarianceBridge {
    private BankStatementBaselineFromVarianceBridge() {}

    public static Map<String, Double> summarizeSweepVariancesForBaseline(List<SweepVariance> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SweepVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<BankStatementBaseline> deriveBankStatementBaselinesFromVariance(List<SweepVariance> items) {
        List<BankStatementBaseline> out = new ArrayList<>();
        for (SweepVariance item : items) {
            BankStatementBaseline derived = BankStatementBaselines.newBankStatementBaseline(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimateBankStatementBaseline(BankStatementBaseline item) {
        return DefaultSweepSlotPolicies.defaultSweepSlotBucket(item.projectedTotal());
    }
}
