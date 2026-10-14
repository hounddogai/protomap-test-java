package com.acme.finance.spendctl.policybreach.breachwindow;

import java.util.ArrayList;
import java.util.List;

public record StrictPolicyBreachWindowNameLengthRule(int maxLength) implements StrictPolicyBreachWindowRule {
    @Override
    public List<String> check(StrictPolicyBreachWindow item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
