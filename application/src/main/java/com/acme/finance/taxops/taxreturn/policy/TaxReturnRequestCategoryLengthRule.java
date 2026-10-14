package com.acme.finance.taxops.taxreturn.policy;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnRequestCategoryLengthRule(int maxLength) implements TaxReturnRequestRule {
    @Override
    public List<String> check(TaxReturnRequest item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
