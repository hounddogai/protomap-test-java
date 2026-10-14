package com.acme.finance.spendctl.policybreach.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachCycleCodeLengthRule(int maxLength) implements PolicyBreachCycleRule {
    @Override
    public List<String> check(PolicyBreachCycle item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
