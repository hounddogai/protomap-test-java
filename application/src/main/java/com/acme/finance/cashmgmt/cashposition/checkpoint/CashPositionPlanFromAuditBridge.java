package com.acme.finance.cashmgmt.cashposition.checkpoint;

import com.acme.finance.cashmgmt.liquidity.draft.LiquidityAudit;
import com.acme.finance.cashmgmt.liquidity.draft.LiquidityAuditPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CashPositionPlanFromAuditBridge {
    private CashPositionPlanFromAuditBridge() {}

    public static Map<String, Double> summarizeLiquidityAuditsForPlan(List<LiquidityAudit> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LiquidityAudit item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<CashPositionPlan> deriveCashPositionPlansFromAudit(List<LiquidityAudit> items) {
        List<CashPositionPlan> out = new ArrayList<>();
        for (LiquidityAudit item : items) {
            CashPositionPlan derived = CashPositionPlans.newCashPositionPlan(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double deriveCashPositionPlan(CashPositionPlan item) {
        return LiquidityAuditPolicies.liquidityAuditWeight(9, true);
    }
}
