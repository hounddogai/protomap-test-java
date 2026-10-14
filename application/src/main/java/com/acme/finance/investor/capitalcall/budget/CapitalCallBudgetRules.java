package com.acme.finance.investor.capitalcall.budget;

import java.util.ArrayList;
import java.util.List;

public final class CapitalCallBudgetRules {
    private CapitalCallBudgetRules() {}

    public static CapitalCallBudgetValidator defaultCapitalCallBudgetValidator() {
        return new CapitalCallBudgetValidator(
                new ArrayList<>(List.of(
                        new CapitalCallBudgetFiscalPeriodLengthRule(3600),
                        new CapitalCallBudgetCodePrefixRule("REF"),
                        new CapitalCallBudgetRequiredNameRule("capital call budget needs this field"),
                        new CapitalCallBudgetRequiredSourceRule("capital call budget needs a value"),
                        new CapitalCallBudgetAllowedNameRule(new ArrayList<>(List.of("scheduled"))),
                        new CapitalCallBudgetCostRangeRule(6.8, 2369.7))));
    }
}
