package com.acme.finance.investor.capitalcall.budget;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallBudgetFiscalPeriodLengthRule(int maxLength) implements CapitalCallBudgetRule {
    @Override
    public List<String> check(CapitalCallBudget item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
