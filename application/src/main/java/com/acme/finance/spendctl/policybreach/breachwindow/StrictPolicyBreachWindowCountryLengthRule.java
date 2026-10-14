package com.acme.finance.spendctl.policybreach.breachwindow;

import java.util.ArrayList;
import java.util.List;

public record StrictPolicyBreachWindowCountryLengthRule(int maxLength) implements StrictPolicyBreachWindowRule {
    @Override
    public List<String> check(StrictPolicyBreachWindow item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
