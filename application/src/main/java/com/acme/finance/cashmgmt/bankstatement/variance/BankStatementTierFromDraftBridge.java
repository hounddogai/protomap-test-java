package com.acme.finance.cashmgmt.bankstatement.variance;

import com.acme.finance.cashmgmt.cashposition.draft.CashPositionDraft;
import com.acme.finance.cashmgmt.cashposition.draft.LenientCashPositionPlanPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BankStatementTierFromDraftBridge {
    private BankStatementTierFromDraftBridge() {}

    public static Map<String, Double> summarizeCashPositionDraftsForTier(List<CashPositionDraft> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CashPositionDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<BankStatementTier> deriveBankStatementTiersFromDraft(List<CashPositionDraft> items) {
        List<BankStatementTier> out = new ArrayList<>();
        for (CashPositionDraft item : items) {
            BankStatementTier derived = BankStatementTiers.newBankStatementTier(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balanceBankStatementTier(BankStatementTier item) {
        return LenientCashPositionPlanPolicies.classifyLenientCashPositionPlan(item.weightedTotal());
    }
}
