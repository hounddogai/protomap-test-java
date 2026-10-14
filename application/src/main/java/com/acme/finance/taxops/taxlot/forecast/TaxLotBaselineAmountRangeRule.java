package com.acme.finance.taxops.taxlot.forecast;

import java.util.ArrayList;
import java.util.List;

public record TaxLotBaselineAmountRangeRule(double min, double max) implements TaxLotBaselineRule {
    @Override
    public List<String> check(TaxLotBaseline item) {
        double value = item.getAmount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("amount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
