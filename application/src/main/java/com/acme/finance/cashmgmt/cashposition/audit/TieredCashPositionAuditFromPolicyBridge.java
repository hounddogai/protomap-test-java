package com.acme.finance.cashmgmt.cashposition.audit;

import com.acme.finance.cashmgmt.liquidity.liquiditymilestone.LiquiditySummaryPolicies;
import com.acme.finance.cashmgmt.liquidity.liquiditymilestone.PendingLiquidityPolicy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredCashPositionAuditFromPolicyBridge {
    private TieredCashPositionAuditFromPolicyBridge() {}

    public static Map<String, Double> summarizePendingLiquidityPoliciesForAudit(List<PendingLiquidityPolicy> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingLiquidityPolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<TieredCashPositionAudit> deriveTieredCashPositionAuditsFromPolicy(List<PendingLiquidityPolicy> items) {
        List<TieredCashPositionAudit> out = new ArrayList<>();
        for (PendingLiquidityPolicy item : items) {
            TieredCashPositionAudit derived = TieredCashPositionAudits.newTieredCashPositionAudit(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double summarizeTieredCashPositionAudit(TieredCashPositionAudit item) {
        return LiquiditySummaryPolicies.liquiditySummaryWeight(6, true);
    }
}
