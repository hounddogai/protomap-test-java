package com.acme.finance.taxops.taxreturn.policy;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnRequestRequiredTitleRule(String message) implements TaxReturnRequestRule {
    @Override
    public List<String> check(TaxReturnRequest item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
