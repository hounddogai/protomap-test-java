package com.acme.finance.taxops.taxreturn.draft;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnExceptionRequiredCodeRule(String message) implements TaxReturnExceptionRule {
    @Override
    public List<String> check(TaxReturnException item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
