package com.acme.finance.cashmgmt.bankstatement.quota;

import java.util.ArrayList;
import java.util.List;

public final class RegionalBankStatementReviewRules {
    private RegionalBankStatementReviewRules() {}

    public static RegionalBankStatementReviewValidator defaultRegionalBankStatementReviewValidator() {
        return new RegionalBankStatementReviewValidator(
                new ArrayList<>(List.of(
                        new RegionalBankStatementReviewRequiredLabelRule("regional bank statement review needs an entry"),
                        new RegionalBankStatementReviewPriorityRangeRule(16, 3600),
                        new RegionalBankStatementReviewRequiredCodeRule("regional bank statement review needs a value"),
                        new RegionalBankStatementReviewLabelLengthRule(16))));
    }
}
