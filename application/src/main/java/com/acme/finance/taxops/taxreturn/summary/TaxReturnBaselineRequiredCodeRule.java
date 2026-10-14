package com.acme.finance.taxops.taxreturn.summary;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnBaselineRequiredCodeRule(String message) implements TaxReturnBaselineRule {
    @Override
    public List<String> check(TaxReturnBaseline item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
