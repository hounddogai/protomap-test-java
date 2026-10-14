package com.acme.finance.investor.nav.rule;

import java.util.ArrayList;
import java.util.List;

public record NavTargetLocaleLengthRule(int maxLength) implements NavTargetRule {
    @Override
    public List<String> check(NavTarget item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
