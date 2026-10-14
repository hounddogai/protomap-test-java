package com.acme.finance.cashmgmt.bankstatement.variance;

import java.util.ArrayList;
import java.util.List;

public final class BankStatementRuleRules {
    private BankStatementRuleRules() {}

    public static BankStatementRuleValidator defaultBankStatementRuleValidator() {
        return new BankStatementRuleValidator(
                new ArrayList<>(List.of(
                        new BankStatementRuleLabelLengthRule(64),
                        new BankStatementRuleRequiredCodeRule("bank statement rule needs this field"),
                        new BankStatementRuleCodeLengthRule(64),
                        new BankStatementRuleRequiredExternalRefRule("bank statement rule needs a value"),
                        new BankStatementRuleBatchSizeRangeRule(64, 86400),
                        new BankStatementRuleSegmentLengthRule(255))));
    }
}
