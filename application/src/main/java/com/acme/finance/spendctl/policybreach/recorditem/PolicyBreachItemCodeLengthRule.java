package com.acme.finance.spendctl.policybreach.recorditem;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachItemCodeLengthRule(int maxLength) implements PolicyBreachItemRule {
    @Override
    public List<String> check(PolicyBreachItem item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
