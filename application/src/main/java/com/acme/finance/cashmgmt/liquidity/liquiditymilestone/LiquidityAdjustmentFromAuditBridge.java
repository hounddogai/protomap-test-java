package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import com.acme.finance.cashmgmt.bankstatement.audit.AdaptiveBankStatementClaimPolicies;
import com.acme.finance.cashmgmt.bankstatement.audit.BankStatementAudit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LiquidityAdjustmentFromAuditBridge {
    private LiquidityAdjustmentFromAuditBridge() {}

    public static Map<String, Double> summarizeBankStatementAuditsForAdjustment(List<BankStatementAudit> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BankStatementAudit item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<LiquidityAdjustment> deriveLiquidityAdjustmentsFromAudit(List<BankStatementAudit> items) {
        List<LiquidityAdjustment> out = new ArrayList<>();
        for (BankStatementAudit item : items) {
            LiquidityAdjustment derived = LiquidityAdjustments.newLiquidityAdjustment(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String deriveLiquidityAdjustment(LiquidityAdjustment item) {
        return AdaptiveBankStatementClaimPolicies.classifyAdaptiveBankStatementClaim(item.projectedExposure());
    }
}
