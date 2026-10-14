package com.acme.finance.credit.limitbreach.breachgroup;

import java.util.ArrayList;
import java.util.List;

public record TieredLimitBreachGroupCountryLengthRule(int maxLength) implements TieredLimitBreachGroupRule {
    @Override
    public List<String> check(TieredLimitBreachGroup item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
