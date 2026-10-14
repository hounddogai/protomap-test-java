package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import java.util.ArrayList;
import java.util.List;

public final class BankStatementPreferenceRules {
    private BankStatementPreferenceRules() {}

    public static BankStatementPreferenceValidator defaultBankStatementPreferenceValidator() {
        return new BankStatementPreferenceValidator(
                new ArrayList<>(List.of(
                        new BankStatementPreferenceRequiredCodeRule("bank statement preference needs a value"),
                        new BankStatementPreferenceRequiredLabelRule("bank statement preference needs this field"),
                        new BankStatementPreferenceRateRangeRule(3.5, 2906.5),
                        new BankStatementPreferenceCapacityRangeRule(80, 86400),
                        new BankStatementPreferenceEntityCodeLengthRule(32))));
    }
}
