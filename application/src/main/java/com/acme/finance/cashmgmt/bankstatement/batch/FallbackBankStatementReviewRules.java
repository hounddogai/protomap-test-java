package com.acme.finance.cashmgmt.bankstatement.batch;

import java.util.ArrayList;
import java.util.List;

public final class FallbackBankStatementReviewRules {
    private FallbackBankStatementReviewRules() {}

    public static FallbackBankStatementReviewValidator defaultFallbackBankStatementReviewValidator() {
        return new FallbackBankStatementReviewValidator(
                new ArrayList<>(List.of(
                        new FallbackBankStatementReviewRequiredCodeRule("fallback bank statement review needs a value"),
                        new FallbackBankStatementReviewRequiredSummaryRule("fallback bank statement review needs this field"),
                        new FallbackBankStatementReviewAllowedCodeRule(
                                new ArrayList<>(List.of("fallback", "lenient", "capped"))),
                        new FallbackBankStatementReviewFxRateRangeRule(5.5, 3390.9),
                        new FallbackBankStatementReviewMinimumRangeRule(0.7, 3026.5),
                        new FallbackBankStatementReviewSummaryLengthRule(3600))));
    }
}
