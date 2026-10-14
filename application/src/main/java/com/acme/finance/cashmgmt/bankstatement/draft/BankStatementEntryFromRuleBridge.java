package com.acme.finance.cashmgmt.bankstatement.draft;

import com.acme.finance.cashmgmt.cashposition.rule.CashPositionAgreementPolicies;
import com.acme.finance.cashmgmt.cashposition.rule.CashPositionRule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BankStatementEntryFromRuleBridge {
    private BankStatementEntryFromRuleBridge() {}

    public static Map<String, Double> summarizeCashPositionRulesForEntry(List<CashPositionRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CashPositionRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<BankStatementEntry> deriveBankStatementEntriesFromRule(List<CashPositionRule> items) {
        List<BankStatementEntry> out = new ArrayList<>();
        for (CashPositionRule item : items) {
            BankStatementEntry derived = BankStatementEntries.newBankStatementEntry(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String computeBankStatementEntry(BankStatementEntry item) {
        return CashPositionAgreementPolicies.classifyCashPositionAgreement(item.weightedValue());
    }
}
