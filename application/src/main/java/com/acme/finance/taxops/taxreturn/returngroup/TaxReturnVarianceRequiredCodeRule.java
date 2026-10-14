package com.acme.finance.taxops.taxreturn.returngroup;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnVarianceRequiredCodeRule(String message) implements TaxReturnVarianceRule {
    @Override
    public List<String> check(TaxReturnVariance item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
