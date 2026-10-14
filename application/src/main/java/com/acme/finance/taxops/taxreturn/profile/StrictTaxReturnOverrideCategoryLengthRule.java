package com.acme.finance.taxops.taxreturn.profile;

import java.util.ArrayList;
import java.util.List;

public record StrictTaxReturnOverrideCategoryLengthRule(int maxLength) implements StrictTaxReturnOverrideRule {
    @Override
    public List<String> check(StrictTaxReturnOverride item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
