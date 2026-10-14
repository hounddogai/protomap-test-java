package com.acme.finance.spendctl.policybreach.draft;

import java.util.ArrayList;
import java.util.List;

public record LenientPolicyBreachForecastCodeLengthRule(int maxLength) implements LenientPolicyBreachForecastRule {
    @Override
    public List<String> check(LenientPolicyBreachForecast item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
