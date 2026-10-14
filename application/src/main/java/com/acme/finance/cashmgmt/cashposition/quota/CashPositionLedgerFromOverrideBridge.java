package com.acme.finance.cashmgmt.cashposition.quota;

import com.acme.finance.cashmgmt.sweep.overrideitem.SweepOverride;
import com.acme.finance.cashmgmt.sweep.overrideitem.SweepRequestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CashPositionLedgerFromOverrideBridge {
    private CashPositionLedgerFromOverrideBridge() {}

    public static Map<String, Double> summarizeSweepOverridesForLedger(List<SweepOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SweepOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<CashPositionLedger> deriveCashPositionLedgersFromOverride(List<SweepOverride> items) {
        List<CashPositionLedger> out = new ArrayList<>();
        for (SweepOverride item : items) {
            CashPositionLedger derived = CashPositionLedgers.newCashPositionLedger(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double resolveCashPositionLedger(CashPositionLedger item) {
        return SweepRequestPolicies.sweepRequestWeight(7, true);
    }
}
