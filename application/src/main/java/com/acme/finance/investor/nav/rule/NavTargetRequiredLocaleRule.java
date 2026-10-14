package com.acme.finance.investor.nav.rule;

import java.util.ArrayList;
import java.util.List;

public record NavTargetRequiredLocaleRule(String message) implements NavTargetRule {
    @Override
    public List<String> check(NavTarget item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
