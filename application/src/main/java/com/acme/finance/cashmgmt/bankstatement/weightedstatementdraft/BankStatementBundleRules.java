package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import java.util.ArrayList;
import java.util.List;

public final class BankStatementBundleRules {
    private BankStatementBundleRules() {}

    public static BankStatementBundleValidator defaultBankStatementBundleValidator() {
        return new BankStatementBundleValidator(
                new ArrayList<>(List.of(
                        new BankStatementBundleAmountRangeRule(7.9, 3562.5),
                        new BankStatementBundleRequiredSourceRule("bank statement bundle needs an entry"),
                        new BankStatementBundleMarginRangeRule(4.8, 3744.1))));
    }
}
