package com.acme.finance.cashmgmt.bankstatement.entry;

import java.util.ArrayList;
import java.util.List;

public final class BankStatementTemplateRules {
    private BankStatementTemplateRules() {}

    public static BankStatementTemplateValidator defaultBankStatementTemplateValidator() {
        return new BankStatementTemplateValidator(
                new ArrayList<>(List.of(
                        new BankStatementTemplateCodePrefixRule("X"),
                        new BankStatementTemplateCodeLengthRule(16),
                        new BankStatementTemplateCostCenterLengthRule(80),
                        new BankStatementTemplateAllowedCostCenterRule(
                                new ArrayList<>(List.of("pending", "default", "weighted"))))));
    }
}
