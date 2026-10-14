package com.acme.finance.cashmgmt.bankstatement.batch;

import java.util.ArrayList;
import java.util.List;

public final class FallbackBankStatementDraftRules {
    private FallbackBankStatementDraftRules() {}

    public static FallbackBankStatementDraftValidator defaultFallbackBankStatementDraftValidator() {
        return new FallbackBankStatementDraftValidator(
                new ArrayList<>(List.of(
                        new FallbackBankStatementDraftExternalRefLengthRule(120),
                        new FallbackBankStatementDraftCodeLengthRule(120),
                        new FallbackBankStatementDraftRequiredExternalRefRule("fallback bank statement draft needs a value"),
                        new FallbackBankStatementDraftAmountRangeRule(1.3, 3926.4),
                        new FallbackBankStatementDraftRequiredCategoryRule("fallback bank statement draft needs a value"),
                        new FallbackBankStatementDraftRequiredLabelRule("fallback bank statement draft needs an entry"))));
    }
}
