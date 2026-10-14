package com.acme.finance.spendctl.policybreach.breachforecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PolicyBreachProfileAllowedLocaleRule(List<String> allowed) implements PolicyBreachProfileRule {
    @Override
    public List<String> check(PolicyBreachProfile item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLocale()))) {
            return new ArrayList<>(List.of(String.format("locale %s is out of range", item.getLocale())));
        }
        return new ArrayList<>();
    }
}
