package com.acme.finance.taxops.taxreturn.group;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnManifestCategoryLengthRule(int maxLength) implements TaxReturnManifestRule {
    @Override
    public List<String> check(TaxReturnManifest item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
