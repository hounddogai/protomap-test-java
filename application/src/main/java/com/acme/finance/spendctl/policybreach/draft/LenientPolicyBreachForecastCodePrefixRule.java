package com.acme.finance.spendctl.policybreach.draft;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LenientPolicyBreachForecastCodePrefixRule(String prefix) implements LenientPolicyBreachForecastRule {
    @Override
    public List<String> check(LenientPolicyBreachForecast item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
