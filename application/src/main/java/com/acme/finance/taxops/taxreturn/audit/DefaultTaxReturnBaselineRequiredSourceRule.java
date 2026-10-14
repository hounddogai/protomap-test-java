package com.acme.finance.taxops.taxreturn.audit;

import java.util.ArrayList;
import java.util.List;

public record DefaultTaxReturnBaselineRequiredSourceRule(String message) implements DefaultTaxReturnBaselineRule {
    @Override
    public List<String> check(DefaultTaxReturnBaseline item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
