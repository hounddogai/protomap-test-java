package com.acme.finance.taxops.taxreturn.preference;

import java.util.ArrayList;
import java.util.List;

public record StrictTaxReturnPreferenceQuantityRangeRule(int min, int max) implements StrictTaxReturnPreferenceRule {
    @Override
    public List<String> check(StrictTaxReturnPreference item) {
        int value = item.getQuantity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("quantity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
