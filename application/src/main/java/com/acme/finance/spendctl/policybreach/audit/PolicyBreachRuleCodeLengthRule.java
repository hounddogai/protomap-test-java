package com.acme.finance.spendctl.policybreach.audit;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachRuleCodeLengthRule(int maxLength) implements PolicyBreachRuleRule {
    @Override
    public List<String> check(PolicyBreachRule item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
