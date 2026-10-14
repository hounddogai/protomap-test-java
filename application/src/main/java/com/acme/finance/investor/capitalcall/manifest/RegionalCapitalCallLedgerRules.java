package com.acme.finance.investor.capitalcall.manifest;

import java.util.ArrayList;
import java.util.List;

public final class RegionalCapitalCallLedgerRules {
    private RegionalCapitalCallLedgerRules() {}

    public static RegionalCapitalCallLedgerValidator defaultRegionalCapitalCallLedgerValidator() {
        return new RegionalCapitalCallLedgerValidator(
                new ArrayList<>(List.of(
                        new RegionalCapitalCallLedgerCodePrefixRule("ACM"),
                        new RegionalCapitalCallLedgerRequiredReviewerRule("regional capital call ledger needs an entry"),
                        new RegionalCapitalCallLedgerRequiredTitleRule("regional capital call ledger needs a value"),
                        new RegionalCapitalCallLedgerAmountRangeRule(1.8, 4677.3),
                        new RegionalCapitalCallLedgerCodeLengthRule(32))));
    }
}
