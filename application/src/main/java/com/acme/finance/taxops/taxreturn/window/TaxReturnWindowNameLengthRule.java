package com.acme.finance.taxops.taxreturn.window;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnWindowNameLengthRule(int maxLength) implements TaxReturnWindowRule {
    @Override
    public List<String> check(TaxReturnWindow item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
