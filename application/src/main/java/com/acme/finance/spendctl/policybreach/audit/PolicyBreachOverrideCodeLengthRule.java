package com.acme.finance.spendctl.policybreach.audit;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachOverrideCodeLengthRule(int maxLength) implements PolicyBreachOverrideRule {
    @Override
    public List<String> check(PolicyBreachOverride item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
