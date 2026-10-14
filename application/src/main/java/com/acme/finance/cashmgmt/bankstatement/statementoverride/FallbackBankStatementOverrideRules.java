package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import java.util.ArrayList;
import java.util.List;

public final class FallbackBankStatementOverrideRules {
    private FallbackBankStatementOverrideRules() {}

    public static FallbackBankStatementOverrideValidator defaultFallbackBankStatementOverrideValidator() {
        return new FallbackBankStatementOverrideValidator(
                new ArrayList<>(List.of(
                        new FallbackBankStatementOverrideGlAccountLengthRule(1000),
                        new FallbackBankStatementOverrideNameLengthRule(255),
                        new FallbackBankStatementOverrideAllowedGlAccountRule(new ArrayList<>()),
                        new FallbackBankStatementOverrideCodeLengthRule(64))));
    }
}
