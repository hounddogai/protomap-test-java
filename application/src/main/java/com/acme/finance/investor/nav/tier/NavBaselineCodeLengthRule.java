package com.acme.finance.investor.nav.tier;

import java.util.ArrayList;
import java.util.List;

public record NavBaselineCodeLengthRule(int maxLength) implements NavBaselineRule {
    @Override
    public List<String> check(NavBaseline item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
