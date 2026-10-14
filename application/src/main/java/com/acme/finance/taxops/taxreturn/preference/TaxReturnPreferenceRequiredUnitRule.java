package com.acme.finance.taxops.taxreturn.preference;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnPreferenceRequiredUnitRule(String message) implements TaxReturnPreferenceRule {
    @Override
    public List<String> check(TaxReturnPreference item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
