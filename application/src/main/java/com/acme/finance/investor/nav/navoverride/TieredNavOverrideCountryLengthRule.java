package com.acme.finance.investor.nav.navoverride;

import java.util.ArrayList;
import java.util.List;

public record TieredNavOverrideCountryLengthRule(int maxLength) implements TieredNavOverrideRule {
    @Override
    public List<String> check(TieredNavOverride item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
