package com.acme.finance.cashmgmt.bankstatement.entry;

import com.acme.finance.cashmgmt.liquidity.draft.LiquidityAudit;
import com.acme.finance.cashmgmt.liquidity.draft.LiquidityAuditPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BankStatementTemplateFromAuditBridge {
    private BankStatementTemplateFromAuditBridge() {}

    public static Map<String, Double> summarizeLiquidityAuditsForTemplate(List<LiquidityAudit> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LiquidityAudit item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<BankStatementTemplate> deriveBankStatementTemplatesFromAudit(List<LiquidityAudit> items) {
        List<BankStatementTemplate> out = new ArrayList<>();
        for (LiquidityAudit item : items) {
            BankStatementTemplate derived = BankStatementTemplates.newBankStatementTemplate(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double rankBankStatementTemplate(BankStatementTemplate item) {
        return LiquidityAuditPolicies.liquidityAuditWeight(8, true);
    }
}
