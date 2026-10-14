package com.acme.finance.taxops.taxreturn.audit;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnCheckpointDiscountRangeRule(double min, double max) implements TaxReturnCheckpointRule {
    @Override
    public List<String> check(TaxReturnCheckpoint item) {
        double value = item.getDiscount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("discount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
