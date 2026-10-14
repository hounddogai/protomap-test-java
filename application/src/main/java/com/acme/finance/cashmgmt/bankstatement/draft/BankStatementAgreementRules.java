package com.acme.finance.cashmgmt.bankstatement.draft;

import java.util.ArrayList;
import java.util.List;

public final class BankStatementAgreementRules {
    private BankStatementAgreementRules() {}

    public static BankStatementAgreementValidator defaultBankStatementAgreementValidator() {
        return new BankStatementAgreementValidator(
                new ArrayList<>(List.of(
                        new BankStatementAgreementCategoryLengthRule(86400),
                        new BankStatementAgreementMinimumRangeRule(4.4, 3386.8),
                        new BankStatementAgreementRequiredNameRule("bank statement agreement needs an entry"))));
    }
}
