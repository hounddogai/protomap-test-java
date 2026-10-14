package com.acme.finance.investor.nav.digest;

import java.util.ArrayList;
import java.util.List;

public record NavGroupUnitLengthRule(int maxLength) implements NavGroupRule {
    @Override
    public List<String> check(NavGroup item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
