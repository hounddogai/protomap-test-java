package com.acme.finance.taxops.taxreturn.preference;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnPreferenceRequiredChannelRule(String message) implements TaxReturnPreferenceRule {
    @Override
    public List<String> check(TaxReturnPreference item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
