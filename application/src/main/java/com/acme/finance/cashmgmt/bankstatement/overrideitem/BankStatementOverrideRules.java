package com.acme.finance.cashmgmt.bankstatement.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class BankStatementOverrideRules {
    private BankStatementOverrideRules() {}

    public static BankStatementOverrideValidator defaultBankStatementOverrideValidator() {
        return new BankStatementOverrideValidator(
                new ArrayList<>(List.of(
                        new BankStatementOverrideRequiredNameRule("bank statement override needs an entry"),
                        new BankStatementOverrideNameLengthRule(86400),
                        new BankStatementOverrideRequiredCostCenterRule("bank statement override needs this field"),
                        new BankStatementOverrideRequiredCodeRule("bank statement override needs an entry"))));
    }
}
