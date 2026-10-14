package com.acme.finance.cashmgmt.cashposition.metric;

import java.util.ArrayList;
import java.util.List;

public record CashPositionPolicyLocaleLengthRule(int maxLength) implements CashPositionPolicyRule {
    @Override
    public List<String> check(CashPositionPolicy item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
