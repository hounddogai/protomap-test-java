package com.acme.finance.taxops.taxreturn.score;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnPolicyRequiredCodeRule(String message) implements TaxReturnPolicyRule {
    @Override
    public List<String> check(TaxReturnPolicy item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
