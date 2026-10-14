package com.acme.finance.spendctl.policybreach.baseline;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachBaselineCodeLengthRule(int maxLength) implements PolicyBreachBaselineRule {
    @Override
    public List<String> check(PolicyBreachBaseline item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
