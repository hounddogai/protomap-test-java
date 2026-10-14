package com.acme.finance.cashmgmt.cashposition.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record CashPositionWindowRequiredNameRule(String message) implements CashPositionWindowRule {
    @Override
    public List<String> check(CashPositionWindow item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
