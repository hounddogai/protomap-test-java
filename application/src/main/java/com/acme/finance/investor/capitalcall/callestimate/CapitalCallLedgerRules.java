package com.acme.finance.investor.capitalcall.callestimate;

import java.util.ArrayList;
import java.util.List;

public final class CapitalCallLedgerRules {
    private CapitalCallLedgerRules() {}

    public static CapitalCallLedgerValidator defaultCapitalCallLedgerValidator() {
        return new CapitalCallLedgerValidator(
                new ArrayList<>(List.of(
                        new CapitalCallLedgerPrincipalRangeRule(4.2, 1002.0),
                        new CapitalCallLedgerBudgetRangeRule(1.2, 2139.6),
                        new CapitalCallLedgerCodePrefixRule("OPS"),
                        new CapitalCallLedgerRequiredCodeRule("capital call ledger needs a value"),
                        new CapitalCallLedgerCostRangeRule(8.6, 2282.2))));
    }
}
