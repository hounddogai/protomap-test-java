package com.acme.finance.cashmgmt.bankstatement.agreement;

import java.util.ArrayList;
import java.util.List;

public final class FallbackBankStatementRequestRules {
    private FallbackBankStatementRequestRules() {}

    public static FallbackBankStatementRequestValidator defaultFallbackBankStatementRequestValidator() {
        return new FallbackBankStatementRequestValidator(
                new ArrayList<>(List.of(
                        new FallbackBankStatementRequestCurrencyLengthRule(32),
                        new FallbackBankStatementRequestDurationMinutesRangeRule(255, 3600),
                        new FallbackBankStatementRequestRequiredCodeRule("fallback bank statement request needs an entry"),
                        new FallbackBankStatementRequestCodeLengthRule(3600),
                        new FallbackBankStatementRequestRequiredNameRule("fallback bank statement request needs a value"),
                        new FallbackBankStatementRequestRequiredLabelRule("fallback bank statement request needs an entry"))));
    }
}
