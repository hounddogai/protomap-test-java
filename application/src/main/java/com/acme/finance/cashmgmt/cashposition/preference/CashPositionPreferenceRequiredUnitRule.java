package com.acme.finance.cashmgmt.cashposition.preference;

import java.util.ArrayList;
import java.util.List;

public record CashPositionPreferenceRequiredUnitRule(String message) implements CashPositionPreferenceRule {
    @Override
    public List<String> check(CashPositionPreference item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
