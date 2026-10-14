package com.acme.finance.taxops.taxreturn.profile;

import java.util.ArrayList;
import java.util.List;

public record PrimaryTaxReturnProfileCategoryLengthRule(int maxLength) implements PrimaryTaxReturnProfileRule {
    @Override
    public List<String> check(PrimaryTaxReturnProfile item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
