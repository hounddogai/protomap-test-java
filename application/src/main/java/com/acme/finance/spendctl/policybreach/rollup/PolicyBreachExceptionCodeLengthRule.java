package com.acme.finance.spendctl.policybreach.rollup;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachExceptionCodeLengthRule(int maxLength) implements PolicyBreachExceptionRule {
    @Override
    public List<String> check(PolicyBreachException item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
