package com.acme.finance.taxops.taxlot.preference;

import java.util.ArrayList;
import java.util.List;

public record TaxLotPreferenceRequiredExternalRefRule(String message) implements TaxLotPreferenceRule {
    @Override
    public List<String> check(TaxLotPreference item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
