package com.acme.finance.taxops.taxreturn.draft;

import java.util.ArrayList;
import java.util.List;

public record DefaultTaxReturnRequestRequiredLocaleRule(String message) implements DefaultTaxReturnRequestRule {
    @Override
    public List<String> check(DefaultTaxReturnRequest item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
