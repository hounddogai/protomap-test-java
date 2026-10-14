package com.acme.finance.taxops.taxreturn.review;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnMappingCodeLengthRule(int maxLength) implements TaxReturnMappingRule {
    @Override
    public List<String> check(TaxReturnMapping item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
