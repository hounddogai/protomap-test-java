package com.acme.finance.cashmgmt.bankstatement.digest;

import java.util.ArrayList;
import java.util.List;

public final class PendingBankStatementEstimateRules {
    private PendingBankStatementEstimateRules() {}

    public static PendingBankStatementEstimateValidator defaultPendingBankStatementEstimateValidator() {
        return new PendingBankStatementEstimateValidator(
                new ArrayList<>(List.of(
                        new PendingBankStatementEstimateNameLengthRule(255),
                        new PendingBankStatementEstimateAllowedNameRule(
                                new ArrayList<>(List.of("seasonal", "legacy", "lenient"))),
                        new PendingBankStatementEstimateTenorDaysRangeRule(16, 32),
                        new PendingBankStatementEstimateRequiredNameRule("pending bank statement estimate needs this field"),
                        new PendingBankStatementEstimateRequiredCodeRule("pending bank statement estimate needs a value"),
                        new PendingBankStatementEstimateCodePrefixRule("X"))));
    }
}
