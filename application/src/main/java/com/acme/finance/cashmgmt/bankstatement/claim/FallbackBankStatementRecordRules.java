package com.acme.finance.cashmgmt.bankstatement.claim;

import java.util.ArrayList;
import java.util.List;

public final class FallbackBankStatementRecordRules {
    private FallbackBankStatementRecordRules() {}

    public static FallbackBankStatementRecordValidator defaultFallbackBankStatementRecordValidator() {
        return new FallbackBankStatementRecordValidator(
                new ArrayList<>(List.of(
                        new FallbackBankStatementRecordRequiredOwnerIdRule("fallback bank statement record needs an entry"),
                        new FallbackBankStatementRecordCodeLengthRule(255),
                        new FallbackBankStatementRecordRequiredContactEmailRule(
                                "fallback bank statement record needs this field"),
                        new FallbackBankStatementRecordRequiredCodeRule("fallback bank statement record needs an entry"),
                        new FallbackBankStatementRecordAllowedPhoneRule(new ArrayList<>(List.of("manual", "default"))),
                        new FallbackBankStatementRecordLabelLengthRule(64))));
    }
}
