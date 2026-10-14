package com.acme.finance.spendctl.policybreach.audit;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachOverrideTitleLengthRule(int maxLength) implements PolicyBreachOverrideRule {
    @Override
    public List<String> check(PolicyBreachOverride item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
