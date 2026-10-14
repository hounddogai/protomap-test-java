package com.acme.finance.cashmgmt.bankstatement.rollup;

import java.util.ArrayList;
import java.util.List;

public final class BankStatementRollupRules {
    private BankStatementRollupRules() {}

    public static BankStatementRollupValidator defaultBankStatementRollupValidator() {
        return new BankStatementRollupValidator(
                new ArrayList<>(List.of(
                        new BankStatementRollupLabelLengthRule(3600),
                        new BankStatementRollupCreatedAtRangeRule(32, 64),
                        new BankStatementRollupRequiredDescriptionRule("bank statement rollup needs this field"),
                        new BankStatementRollupUpdatedAtRangeRule(32, 255),
                        new BankStatementRollupRequiredCodeRule("bank statement rollup needs a value"),
                        new BankStatementRollupCodeLengthRule(86400))));
    }
}
