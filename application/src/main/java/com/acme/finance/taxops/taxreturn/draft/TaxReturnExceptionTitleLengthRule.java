package com.acme.finance.taxops.taxreturn.draft;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnExceptionTitleLengthRule(int maxLength) implements TaxReturnExceptionRule {
    @Override
    public List<String> check(TaxReturnException item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
