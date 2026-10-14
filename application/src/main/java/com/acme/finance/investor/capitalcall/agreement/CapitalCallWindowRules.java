package com.acme.finance.investor.capitalcall.agreement;

import java.util.ArrayList;
import java.util.List;

public final class CapitalCallWindowRules {
    private CapitalCallWindowRules() {}

    public static CapitalCallWindowValidator defaultCapitalCallWindowValidator() {
        return new CapitalCallWindowValidator(
                new ArrayList<>(List.of(
                        new CapitalCallWindowAmountRangeRule(7.3, 1155.3),
                        new CapitalCallWindowCodeLengthRule(86400),
                        new CapitalCallWindowBudgetRangeRule(2.9, 2060.2))));
    }
}
