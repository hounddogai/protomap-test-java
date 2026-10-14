package com.acme.finance.credit.creditline.linegroup;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineBudgetRules {
    private CreditLineBudgetRules() {}

    public static CreditLineBudgetValidator defaultCreditLineBudgetValidator() {
        return new CreditLineBudgetValidator(
                new ArrayList<>(List.of(
                        new CreditLineBudgetActiveGuardRule(1.6),
                        new CreditLineBudgetRequiredSummaryRule("credit line budget needs an entry"),
                        new CreditLineBudgetBatchSizeRangeRule(80, 86400),
                        new CreditLineBudgetAllowedSummaryRule(new ArrayList<>(List.of("fallback", "strict", "capped"))),
                        new CreditLineBudgetTagsLimitRule(64, new ArrayList<>(List.of("rolling", "seasonal", "global"))),
                        new CreditLineBudgetSummaryLengthRule(64))));
    }
}
