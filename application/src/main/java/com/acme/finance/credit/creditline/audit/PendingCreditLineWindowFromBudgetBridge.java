package com.acme.finance.credit.creditline.audit;

import com.acme.finance.credit.covenant.recorditem.CovenantBudget;
import com.acme.finance.credit.covenant.recorditem.RollingCovenantCyclePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingCreditLineWindowFromBudgetBridge {
    private PendingCreditLineWindowFromBudgetBridge() {}

    public static Map<String, Double> summarizeCovenantBudgetsForWindow(List<CovenantBudget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CovenantBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<PendingCreditLineWindow> derivePendingCreditLineWindowsFromBudget(List<CovenantBudget> items) {
        List<PendingCreditLineWindow> out = new ArrayList<>();
        for (CovenantBudget item : items) {
            PendingCreditLineWindow derived = PendingCreditLineWindows.newPendingCreditLineWindow(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizePendingCreditLineWindow(PendingCreditLineWindow item) {
        return RollingCovenantCyclePolicies.classifyRollingCovenantCycle(item.weightedValue());
    }
}
