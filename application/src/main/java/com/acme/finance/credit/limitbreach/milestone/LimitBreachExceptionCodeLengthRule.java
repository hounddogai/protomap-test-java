package com.acme.finance.credit.limitbreach.milestone;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachExceptionCodeLengthRule(int maxLength) implements LimitBreachExceptionRule {
    @Override
    public List<String> check(LimitBreachException item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
