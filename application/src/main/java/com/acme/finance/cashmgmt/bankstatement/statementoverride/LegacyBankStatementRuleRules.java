package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import java.util.ArrayList;
import java.util.List;

public final class LegacyBankStatementRuleRules {
    private LegacyBankStatementRuleRules() {}

    public static LegacyBankStatementRuleValidator defaultLegacyBankStatementRuleValidator() {
        return new LegacyBankStatementRuleValidator(
                new ArrayList<>(List.of(
                        new LegacyBankStatementRuleCodeLengthRule(3600),
                        new LegacyBankStatementRuleRequiredChannelRule("legacy bank statement rule needs an entry"),
                        new LegacyBankStatementRuleAllowedCodeRule(new ArrayList<>()),
                        new LegacyBankStatementRuleVersionRangeRule(16, 255),
                        new LegacyBankStatementRuleRequiredLabelRule("legacy bank statement rule needs an entry"))));
    }
}
