package com.acme.finance.credit.limitbreach.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record RollingLimitBreachOverrideCodeLengthRule(int maxLength) implements RollingLimitBreachOverrideRule {
    @Override
    public List<String> check(RollingLimitBreachOverride item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
