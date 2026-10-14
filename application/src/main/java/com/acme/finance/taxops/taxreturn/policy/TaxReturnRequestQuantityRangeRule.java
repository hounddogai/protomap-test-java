package com.acme.finance.taxops.taxreturn.policy;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnRequestQuantityRangeRule(int min, int max) implements TaxReturnRequestRule {
    @Override
    public List<String> check(TaxReturnRequest item) {
        int value = item.getQuantity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("quantity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
