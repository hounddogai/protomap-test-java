package com.acme.finance.taxops.taxreturn.window;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnWindowRegionLengthRule(int maxLength) implements TaxReturnWindowRule {
    @Override
    public List<String> check(TaxReturnWindow item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
