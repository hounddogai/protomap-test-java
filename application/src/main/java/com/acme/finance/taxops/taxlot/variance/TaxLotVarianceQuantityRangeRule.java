package com.acme.finance.taxops.taxlot.variance;

import java.util.ArrayList;
import java.util.List;

public record TaxLotVarianceQuantityRangeRule(int min, int max) implements TaxLotVarianceRule {
    @Override
    public List<String> check(TaxLotVariance item) {
        int value = item.getQuantity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("quantity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
