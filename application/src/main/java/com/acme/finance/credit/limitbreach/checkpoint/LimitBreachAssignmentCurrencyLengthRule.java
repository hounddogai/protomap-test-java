package com.acme.finance.credit.limitbreach.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachAssignmentCurrencyLengthRule(int maxLength) implements LimitBreachAssignmentRule {
    @Override
    public List<String> check(LimitBreachAssignment item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
