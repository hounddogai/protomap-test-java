package com.acme.finance.investor.nav.budget;

import java.util.ArrayList;
import java.util.List;

public record NavAdjustmentTitleLengthRule(int maxLength) implements NavAdjustmentRule {
    @Override
    public List<String> check(NavAdjustment item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
