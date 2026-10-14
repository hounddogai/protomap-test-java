package com.acme.finance.cashmgmt.cashposition.forecast;

import java.util.ArrayList;
import java.util.List;

public record CashPositionTierTitleLengthRule(int maxLength) implements CashPositionTierRule {
    @Override
    public List<String> check(CashPositionTier item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
