package com.acme.finance.investor.nav.budget;

import java.util.ArrayList;
import java.util.List;

public record NavAdjustmentCodeLengthRule(int maxLength) implements NavAdjustmentRule {
    @Override
    public List<String> check(NavAdjustment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
