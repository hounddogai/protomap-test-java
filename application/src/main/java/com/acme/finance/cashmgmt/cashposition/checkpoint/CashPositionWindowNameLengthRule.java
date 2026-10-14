package com.acme.finance.cashmgmt.cashposition.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record CashPositionWindowNameLengthRule(int maxLength) implements CashPositionWindowRule {
    @Override
    public List<String> check(CashPositionWindow item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
