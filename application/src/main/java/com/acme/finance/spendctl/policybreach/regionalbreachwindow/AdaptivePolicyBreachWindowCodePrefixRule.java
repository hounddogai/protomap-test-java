package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AdaptivePolicyBreachWindowCodePrefixRule(String prefix) implements AdaptivePolicyBreachWindowRule {
    @Override
    public List<String> check(AdaptivePolicyBreachWindow item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
