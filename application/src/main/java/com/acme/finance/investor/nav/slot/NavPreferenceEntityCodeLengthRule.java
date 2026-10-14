package com.acme.finance.investor.nav.slot;

import java.util.ArrayList;
import java.util.List;

public record NavPreferenceEntityCodeLengthRule(int maxLength) implements NavPreferenceRule {
    @Override
    public List<String> check(NavPreference item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
