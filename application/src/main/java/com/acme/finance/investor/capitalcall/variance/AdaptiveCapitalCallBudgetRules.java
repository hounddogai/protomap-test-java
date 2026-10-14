package com.acme.finance.investor.capitalcall.variance;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveCapitalCallBudgetRules {
    private AdaptiveCapitalCallBudgetRules() {}

    public static AdaptiveCapitalCallBudgetValidator defaultAdaptiveCapitalCallBudgetValidator() {
        return new AdaptiveCapitalCallBudgetValidator(
                new ArrayList<>(List.of(
                        new AdaptiveCapitalCallBudgetCodePrefixRule("X"),
                        new AdaptiveCapitalCallBudgetFiscalPeriodLengthRule(64),
                        new AdaptiveCapitalCallBudgetEntityCodeLengthRule(80),
                        new AdaptiveCapitalCallBudgetRetriesRangeRule(16, 1000),
                        new AdaptiveCapitalCallBudgetAllowedFiscalPeriodRule(
                                new ArrayList<>(List.of("fallback", "strict", "lenient"))))));
    }
}
