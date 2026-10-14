package com.acme.finance.investor.capitalcall.calltier;

import java.util.ArrayList;
import java.util.List;

public final class CapitalCallExceptionRules {
    private CapitalCallExceptionRules() {}

    public static CapitalCallExceptionValidator defaultCapitalCallExceptionValidator() {
        return new CapitalCallExceptionValidator(
                new ArrayList<>(List.of(
                        new CapitalCallExceptionLedgerCodeLengthRule(1000),
                        new CapitalCallExceptionRequiredNameRule("capital call exception needs a value"),
                        new CapitalCallExceptionCodeLengthRule(32),
                        new CapitalCallExceptionQuantityRangeRule(255, 3600),
                        new CapitalCallExceptionCreatedAtRangeRule(255, 3600),
                        new CapitalCallExceptionRequiredLedgerCodeRule("capital call exception needs an entry"))));
    }
}
